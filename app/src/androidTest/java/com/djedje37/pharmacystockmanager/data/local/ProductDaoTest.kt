package com.djedje37.pharmacystockmanager.data.local

import android.content.Context
import androidx.room3.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.djedje37.pharmacystockmanager.data.local.dao.BatchDao
import com.djedje37.pharmacystockmanager.data.local.dao.ProductDao
import com.djedje37.pharmacystockmanager.data.local.entity.BatchEntity
import com.djedje37.pharmacystockmanager.data.local.entity.ProductEntity
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class ProductDaoTest {
    private lateinit var db: PharmacyDatabase
    private lateinit var productDao: ProductDao

    private lateinit var batchDao: BatchDao

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, PharmacyDatabase::class.java).build()
        productDao = db.productDao()
        batchDao = db.batchDao()
    }

    @After
    fun closeDb() {
        db.close()
    }
    @Test
    fun theTestRunsOnTheEmulator() {
        assertTrue(true)
    }

    private fun batchEntity(productId: Long, quantity: Int) = BatchEntity(
        id = 0,
        productId = productId,
        quantity = quantity,
        expirationDate = "2030-01-01",
        receivedDate = "2026-01-01",
        purchasePrice = 5.0,
    )
    private fun productEntity(cip: String, name: String) = ProductEntity(
        cip = cip,
        name = name,
        category = "COMPRIME",
        publicPrice = 10.0,
        reimbursementBase = 10.0,
        vatRate = 1,
        alertThreshold = 3,
        geoCode = "",
    )

    @Test
    fun insertProductCanReadBack()  = runTest {
        productDao.insert(productEntity("Comprime1", "Doliprane"))

        val result = productDao.observeAllWithBatches().first()
        assertEquals(1, result.size)
        assertEquals("Doliprane", result.first().product.name)
        assertTrue(result.first().batches.isEmpty())
    }

    @Test
    fun countByCipReturnsTheNumberOfMatchingProducts() = runTest {
        productDao.insert(productEntity(cip = "123", name = "Doliprane"))
        productDao.insert(productEntity("456", "Aspirine"))

        assertEquals(1, productDao.countByCip("456"))
        assertEquals(0, productDao.countByCip("999"))
    }

    @Test
    fun insertWithExistingCipIgnored() = runTest {
        productDao.insert(productEntity("Coprime1", "Doliprane"))

        val result = productDao.insert(productEntity("Coprime1", "Doliprane"))
        assertEquals(-1L, result)
        val products = productDao.observeAllWithBatches().first()
        assertEquals(1, products.size)
        assertEquals("Doliprane", products.first().product.name)

    }

    @Test
    fun productsAreReturnedWithTheirOwnBatches() = runTest {
        val idA = productDao.insert(productEntity("A", "Aspirine"))
        val idB = productDao.insert(productEntity("B", "Doliprane"))
        batchDao.insertAll(
            listOf(
                batchEntity(idA, 10),
                batchEntity(idB, 13),
                batchEntity(idB, 1),
            )
        )

        val products = productDao.observeAllWithBatches().first()

        val a = products.first { it.product.cip == "A"}
        val b = products.first { it.product.cip == "B"}
        assertEquals(listOf(10), a.batches.map { it.quantity })
        assertEquals(2, b.batches.size)
        assertEquals(14, b.batches.sumOf { it.quantity })
        assertTrue(b.batches.all { it.productId == idB })
    }
}