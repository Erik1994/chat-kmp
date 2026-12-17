package com.plcoding.chat.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.plcoding.chat.database.entities.ChatParticipantCrossRef
import com.plcoding.chat.database.entities.ChatParticipantEntity

@Dao
interface ChatParticipantsCrossRefDao {

    @Upsert
    suspend fun upsertCrossRefs(crossRefs: List<ChatParticipantCrossRef>)

    @Query("SELECT userId FROM chatparticipantcrossref WHERE chatId = :chatId")
    suspend fun getActiveParticipantIdsByChat(chatId: String): List<String>

    @Query("SELECT userId FROM chatparticipantcrossref WHERE chatId = :chatId")
    suspend fun getAllParticipantIdsByChat(chatId: String): List<String>

    @Query(
        """
            UPDATE chatparticipantcrossref
            SET isActive = 0
            WHERE chatId = :chatId AND userID IN (:userIds)
        """
    )
    suspend fun markParticipantsAsInactive(chatId: String, userIds: List<String>)


    @Query(
        """
            UPDATE chatparticipantcrossref
            SET isActive = 1
            WHERE chatId = :chatId AND userID IN (:userIds)
        """
    )
    suspend fun reactivateParticipantsAsInactive(chatId: String, userIds: List<String>)


    @Transaction
    suspend fun syncChatParticipants(
        chatId: String,
        participants: List<ChatParticipantEntity>
    ) {
        if (participants.isEmpty()) return

        val serverParticipantIds = participants.map { it.userId }.toSet()
        val allLocalParticipantsIds = getAllParticipantIdsByChat(chatId).toSet()
        val activeLocalParticipantIds = getActiveParticipantIdsByChat(chatId).toSet()
        val inactiveLocalParticipantIds = allLocalParticipantsIds - activeLocalParticipantIds

        val participantsToReactivate = serverParticipantIds.intersect(inactiveLocalParticipantIds)
        val participantsToDeactivate = activeLocalParticipantIds - serverParticipantIds

        reactivateParticipantsAsInactive(chatId, participantsToReactivate.toList())
        markParticipantsAsInactive(chatId, participantsToDeactivate.toList())

        val completelyNewParticipantIds = serverParticipantIds - allLocalParticipantsIds
        val newCrossRefs = completelyNewParticipantIds.map {
            ChatParticipantCrossRef(
                chatId = chatId,
                userId = it,
                isActive = true
            )
        }
        upsertCrossRefs(newCrossRefs)
    }
}