package com.example.avantamotors.domain.model

enum class OrderStatus(val status: String) {
    NEW("Ожидает"),
    IN_PROGRESS("В работе"),
    COMPLETED("Выполнен"),
    CANCELLED("Отменен")
}