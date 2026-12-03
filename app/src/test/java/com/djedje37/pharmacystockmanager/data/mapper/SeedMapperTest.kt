package com.djedje37.pharmacystockmanager.data.mapper

import com.djedje37.pharmacystockmanager.data.local.seed.SeedProductDto
import com.djedje37.pharmacystockmanager.data.local.seed.toEntity
import com.djedje37.pharmacystockmanager.domain.model.ProductCategory
import junit.framework.TestCase.assertEquals
import org.junit.Test

class SeedMapperTest {
    @Test
    fun toEntityStoresCategoryAsEnumNameWhenSeedUsesLabel() {
        val dto = SeedProductDto(cip = "123", name = "Doliprane", category = "Comprimé")

        val entity = dto.toEntity()

        assertEquals("COMPRIME", entity.category)
    }

    @Test
    fun seededProductKeepsItsCategoryAfterReadingFromDatabase() {
        val dto = SeedProductDto(cip = "123", name = "Doliprane", category = "Comprimé")

        val product = dto.toEntity().toDomain(emptyList())

        assertEquals(ProductCategory.COMPRIME, product.category)
    }
}