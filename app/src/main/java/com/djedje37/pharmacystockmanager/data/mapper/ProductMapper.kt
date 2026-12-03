package com.djedje37.pharmacystockmanager.data.mapper

import com.djedje37.pharmacystockmanager.data.local.entity.ProductEntity
import com.djedje37.pharmacystockmanager.data.local.relation.ProductWithBatches
import com.djedje37.pharmacystockmanager.domain.model.Batch
import com.djedje37.pharmacystockmanager.domain.model.Product
import com.djedje37.pharmacystockmanager.domain.model.ProductCategory
import com.djedje37.pharmacystockmanager.domain.model.VATRate
import java.time.LocalDate


// entity to Domain model
fun ProductEntity.toDomain(batches: List<Batch>) = Product(
    id = id,
    cip = cip,
    name = name,
    category = ProductCategory.fromName(category),
    publicPrice = publicPrice,
    reimbursementBase = reimbursementBase,
    vatRate = VATRate.fromRaw(vatRate),
    alertThreshold = alertThreshold,
    geoCode = geoCode,
    batches = batches,
    )

fun Product.toEntity() = ProductEntity(
    id = id,
    cip = cip,
    name = name,
    category = category.name,
    publicPrice = publicPrice,
    reimbursementBase = reimbursementBase,
    vatRate = vatRate.rawValue,
    alertThreshold = alertThreshold,
    geoCode = geoCode,
)

fun ProductWithBatches.toDomain() =
    product.toDomain(batches.map { it.toDomain() })