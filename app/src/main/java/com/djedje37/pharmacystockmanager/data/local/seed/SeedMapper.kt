package com.djedje37.pharmacystockmanager.data.local.seed

import com.djedje37.pharmacystockmanager.data.local.entity.BatchEntity
import com.djedje37.pharmacystockmanager.data.local.entity.ProductEntity
import com.djedje37.pharmacystockmanager.domain.model.ProductCategory


// JSon -> Room

fun SeedProductDto.toEntity() = ProductEntity(
    cip = cip,
    name = name,
    category = ProductCategory.fromRaw(category).name ,
    publicPrice = publicPrice,
    reimbursementBase = reimbursementBase,
    vatRate = vatRate,
    alertThreshold = alertThreshold,
    geoCode = geoCode
)

fun BatchPlan.toEntity(productId: Long) = BatchEntity(
    productId = productId,
    quantity = quantity,
    expirationDate = expirationDate.toString(),
    receivedDate = receiveDate.toString(),
    purchasePrice = purchasePrice

)