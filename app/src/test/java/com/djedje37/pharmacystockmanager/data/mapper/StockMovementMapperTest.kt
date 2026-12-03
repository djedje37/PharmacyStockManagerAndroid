package com.djedje37.pharmacystockmanager.data.mapper

import com.djedje37.pharmacystockmanager.data.local.entity.StockMovementEntity
import com.djedje37.pharmacystockmanager.domain.model.MovementType
import com.djedje37.pharmacystockmanager.domain.model.StockMovement
import junit.framework.TestCase.assertEquals
import org.junit.Test
import java.time.LocalDate

class StockMovementMapperTest {

    @Test
    fun toDomainConvertsIsoStringsToLocalDates() {
        val stockMovement = StockMovementEntity(
            id = 1,
            productId = 1,
            type = MovementType.EXIT,
            date =  "2026-12-01",
            quantity = 10
        )
        assertEquals(stockMovement.toDomain().date, LocalDate.of(2026, 12, 1))
    }


    @Test
    fun toDomainConvertsTypeNameToMovementType() {
        val entity = StockMovementEntity(
            id = 1,
            productId = 1,
            type = MovementType.EXIT,
            date =  "2026-12-01",
            quantity = 10
        )

        assertEquals(entity.toDomain().type, MovementType.EXIT)
    }
    @Test
    fun toEntityWriteLocalDatesAsIsoStrings() {
        val stockMovement = StockMovement(
            id = 1,
            productId = 1,
            type = MovementType.EXIT,
            date = LocalDate.of(2026, 12, 1),
            quantity = 10
        )

        assertEquals(stockMovement.toEntity().date, "2026-12-01")
    }

    @Test
    fun toEntityWritesTypeAsEnumName() {
        val movement = StockMovement(
            id = 1, productId = 1, type = MovementType.ENTRY,
            date = LocalDate.of(2026, 12, 1), quantity = 10,
        )
        assertEquals(MovementType.ENTRY, movement.toEntity().type)
    }

    @Test
    fun toEntityThenToDomainReturnsTheSameMovement() {
        val original = StockMovement(
            id = 1, productId = 1, type = MovementType.EXIT,
            date = LocalDate.of(2026, 12, 1), quantity = 10,
        )

        assertEquals(original, original.toEntity().toDomain())
    }
}