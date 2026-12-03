package com.djedje37.pharmacystockmanager.data.mapper

import com.djedje37.pharmacystockmanager.data.local.entity.BatchEntity
import com.djedje37.pharmacystockmanager.testing.batch
import com.djedje37.pharmacystockmanager.testing.product
import junit.framework.TestCase.assertEquals
import org.junit.Test
import java.time.LocalDate

class BatchMapperTest {

    @Test
    fun toDomainConvertsIsoStringsToLocalDates() {
        val batch = BatchEntity(
            id = 1,
            productId = 1,
            expirationDate = "2030-01-01",
            receivedDate = "2026-01-01",
            purchasePrice = 20.0,
            quantity = 10
        )

        assertEquals(batch.toDomain().expirationDate, LocalDate.of(2030, 1, 1))
        assertEquals(batch.toDomain().receivedDate, LocalDate.of(2026, 1, 1))
    }

    @Test
    fun toEntityWriteLocalDatesAsIsoStrings() {
        val batch = batch(
            id = 1,
            productId = 1,
            quantity = 10,
            expirationDate = LocalDate.of(2030, 1, 1),
            receivedDate = LocalDate.of(2026, 1, 1)
        )
        assertEquals(batch.toEntity().expirationDate, "2030-01-01")
        assertEquals(batch.toEntity().receivedDate, "2026-01-01")
    }

    @Test
    fun toEntityThenToDomainReturnsTheSameBatch() {
        val originalBatch = batch(
            id = 1,
            productId = 1,
            quantity = 10,
            expirationDate = LocalDate.of(2030, 1, 1),
            receivedDate = LocalDate.of(2026, 1, 1)
        )
        val batchEntity = originalBatch.toEntity()
        val restoreBatch = batchEntity.toDomain()
        assertEquals(originalBatch, restoreBatch)
    }
}