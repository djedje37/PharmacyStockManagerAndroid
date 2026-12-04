package com.djedje37.pharmacystockmanager.data.local

import android.content.Context
import androidx.room3.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.djedje37.pharmacystockmanager.data.local.seed.DatabaseSeeder
import com.djedje37.pharmacystockmanager.domain.model.ProductCategory
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.collections.all

@RunWith(AndroidJUnit4::class)
class DatabaseSeederTest {
    private lateinit var db: PharmacyDatabase
    private lateinit var seeder: DatabaseSeeder

    @Test
    fun seedStoresCategoriesAsEnumNames() = runTest {
        seeder.seedIfEmpty()
        val products = db.productDao().observeAllWithBatches().first()
        val validNames = ProductCategory.entries.map {
            it.name
        }
        assertTrue(products.isNotEmpty())
        assertTrue(products.all { it.product.category in validNames })
        assertTrue(products.any { it.product.category != "AUTRE"})

    }

    @Test
    fun seedCreatesBatchesForProductsWithStock() = runTest {
        seeder.seedIfEmpty()
        val products = db.productDao().observeAllWithBatches().first()

        val allBatches = products.flatMap { it.batches }

        assertTrue(allBatches.isNotEmpty())
        assertTrue(allBatches.all { it.quantity > 0})
        assertTrue(allBatches.all { it.receivedDate != null && it.expirationDate != null })
        assertTrue(allBatches.all { it.receivedDate!! < it.expirationDate!! })

    }

    @Test
    fun seedingTwiceDoesNotDuplicateProducts() = runTest {
        seeder.seedIfEmpty()
        val countAfterFirst = db.productDao().count()

        seeder.seedIfEmpty()

        assertEquals(countAfterFirst, db.productDao().count())
        assertTrue(countAfterFirst > 0)
    }

    @Before
    fun createDB() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, PharmacyDatabase::class.java).build()

        seeder = DatabaseSeeder(
            context = context,
            productDao = db.productDao(),
            batchDao = db.batchDao(),
            movementDao = db.stockMovementDao()
        )

    }

    @After
    fun closeDb() {
        db.close()
    }

}