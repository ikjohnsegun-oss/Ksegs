package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PrintOrderDao {
    @Query("SELECT * FROM print_orders ORDER BY timestamp DESC")
    fun getAllOrders(): Flow<List<PrintOrder>>

    @Query("SELECT * FROM print_orders WHERE id = :id")
    suspend fun getOrderById(id: Long): PrintOrder?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: PrintOrder): Long

    @Query("UPDATE print_orders SET status = :newStatus WHERE id = :id")
    suspend fun updateOrderStatus(id: Long, newStatus: String)

    @Query("DELETE FROM print_orders WHERE id = :id")
    suspend fun deleteOrder(id: Long)
}

@Dao
interface ResourceDao {
    @Query("SELECT * FROM resources ORDER BY id DESC")
    fun getAllResources(): Flow<List<ResourceItem>>

    @Query("SELECT * FROM resources WHERE isSaved = 1 ORDER BY id DESC")
    fun getSavedResources(): Flow<List<ResourceItem>>

    @Query("SELECT * FROM resources WHERE title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%'")
    fun searchResources(query: String): Flow<List<ResourceItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResource(resource: ResourceItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllResources(resources: List<ResourceItem>)

    @Query("UPDATE resources SET isSaved = :isSaved WHERE id = :id")
    suspend fun toggleSaveResource(id: Long, isSaved: Boolean)

    @Query("UPDATE resources SET downloadCount = downloadCount + 1 WHERE id = :id")
    suspend fun incrementDownloadCount(id: Long)
}

@Dao
interface QuoteDao {
    @Query("SELECT * FROM quote_requests ORDER BY timestamp DESC")
    fun getAllQuotes(): Flow<List<QuoteRequest>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuote(quote: QuoteRequest): Long

    @Query("UPDATE quote_requests SET status = :status WHERE id = :id")
    suspend fun updateQuoteStatus(id: Long, status: String)
}

@Dao
interface OpportunityDao {
    @Query("SELECT * FROM opportunities ORDER BY id DESC")
    fun getAllOpportunities(): Flow<List<OpportunityItem>>

    @Query("SELECT * FROM opportunities WHERE isSaved = 1 ORDER BY id DESC")
    fun getSavedOpportunities(): Flow<List<OpportunityItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOpportunity(item: OpportunityItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllOpportunities(items: List<OpportunityItem>)

    @Query("UPDATE opportunities SET isSaved = :isSaved WHERE id = :id")
    suspend fun toggleSaveOpportunity(id: Long, isSaved: Boolean)
}
