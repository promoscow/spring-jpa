package ru.xpendence.jpa.domain

import jakarta.persistence.*
import java.util.*

@Entity
@Table(name = "restaurants")
class Restaurant(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: UUID? = null,

    @Column(name = "name")
    var name: String? = null,

    @OneToMany(mappedBy = "restaurant", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    val dishes: List<Dish> = listOf()
)
