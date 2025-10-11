package ru.xpendence.jpa.domain

import jakarta.persistence.*
import java.time.LocalDate
import java.util.*

@Entity
@Table(name = "orders")
class Order(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: UUID? = null,

    @Column(name = "date")
    var date: LocalDate? = null,

    @ManyToOne(fetch = FetchType.LAZY, cascade = [CascadeType.DETACH])
    @JoinColumn(name = "user_id", nullable = true)
    val user: User? = null,

    @ManyToOne(fetch = FetchType.LAZY, cascade = [CascadeType.DETACH])
    @JoinColumn(name = "dish_id", nullable = true)
    var dish: Dish? = null
)