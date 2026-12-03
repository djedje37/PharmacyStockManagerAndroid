package com.djedje37.pharmacystockmanager.data.mapper

import android.util.Log
import com.djedje37.pharmacystockmanager.data.local.entity.ProductEntity
import com.djedje37.pharmacystockmanager.domain.model.ProductCategory
import com.djedje37.pharmacystockmanager.domain.model.VATRate
import com.djedje37.pharmacystockmanager.testing.batch
import com.djedje37.pharmacystockmanager.testing.product
import junit.framework.TestCase.assertEquals
import org.junit.Test

class ProductMapperTest {

    @Test
    fun toEntityThenToDomainReturnsTheSameProduct() {

        val origin = product(
            id = 1,
            cip = "1",
            name = "Doliprane",
            alertThreshold = 3,
            batches = listOf(
                batch(id = 1 , quantity = 5),
                batch(id = 2 , quantity = 4),
            )
        )

        val restored = origin.toEntity().toDomain(origin.batches)

        assertEquals(restored, origin)


    }


    @Test
    fun toEntityStoresCategoryAsNameAndVatRateAsInt() {
        val product = product()

        val entity = product.toEntity()

        assertEquals(product.category.name, entity.category)
        assertEquals(product.vatRate.rawValue, entity.vatRate)
    }

    @Test
    fun toDomainFallsBackToAutreWhenCategoryIsUnknown() {
        val entity = ProductEntity(
            id = 1,
            cip = "123",
            name = "Doliprane",
            category = "CATEGORIE_INCONNUE",
            publicPrice = 10.0,
            reimbursementBase = 10.0,
            vatRate = VATRate.entries.first().rawValue,
            alertThreshold = 3,
            geoCode = "",
        )

        val product = entity.toDomain(emptyList())

        assertEquals(ProductCategory.AUTRE, product.category)
    }

    @Test
    fun everyCategorySurvivesTheRoundTrip() {
        ProductCategory.entries.forEach { category ->
            val original = product().copy(category = category)

            val restored = original.toEntity().toDomain(emptyList())

            assertEquals(category, restored.category)
        }
    }
}