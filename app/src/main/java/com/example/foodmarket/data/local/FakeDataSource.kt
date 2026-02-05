package com.example.foodmarket.data.local

import com.example.foodmarket.data.model.Category
import com.example.foodmarket.data.model.Product

object FakeDataSource {
    val categories = listOf(
        Category("all", "All"),
        Category("fruits", "Fruits"),
        Category("veggies", "Vegetables"),
        Category("dairy", "Dairy"),
        Category("bakery", "Bakery"),
        Category("snacks", "Snacks")
    )

    val products = listOf(
        Product(
            id = "p1",
            name = "Honeycrisp Apples",
            categoryId = "fruits",
            price = 3.99,
            unit = "1 lb",
            rating = 4.8,
            description = "Crisp, sweet apples perfect for snacking."
        ),
        Product(
            id = "p2",
            name = "Organic Bananas",
            categoryId = "fruits",
            price = 1.49,
            unit = "1 lb",
            rating = 4.5,
            description = "Naturally sweet bananas from sustainable farms."
        ),
        Product(
            id = "p3",
            name = "Baby Spinach",
            categoryId = "veggies",
            price = 2.79,
            unit = "10 oz",
            rating = 4.6,
            description = "Tender baby spinach for salads and smoothies."
        ),
        Product(
            id = "p4",
            name = "Avocado",
            categoryId = "veggies",
            price = 1.99,
            unit = "each",
            rating = 4.7,
            description = "Creamy Hass avocados for toast and bowls."
        ),
        Product(
            id = "p5",
            name = "Whole Milk",
            categoryId = "dairy",
            price = 3.49,
            unit = "1 gal",
            rating = 4.4,
            description = "Fresh whole milk from local dairies."
        ),
        Product(
            id = "p6",
            name = "Greek Yogurt",
            categoryId = "dairy",
            price = 4.29,
            unit = "32 oz",
            rating = 4.5,
            description = "Protein-rich yogurt with a creamy texture."
        ),
        Product(
            id = "p7",
            name = "Sourdough Bread",
            categoryId = "bakery",
            price = 4.99,
            unit = "1 loaf",
            rating = 4.9,
            description = "Artisan sourdough baked fresh every morning."
        ),
        Product(
            id = "p8",
            name = "Granola Bars",
            categoryId = "snacks",
            price = 5.49,
            unit = "6 pack",
            rating = 4.3,
            description = "Energy-packed bars with oats and honey."
        ),
        Product(
            id = "p9",
            name = "Cherry Tomatoes",
            categoryId = "veggies",
            price = 2.39,
            unit = "1 pint",
            rating = 4.6,
            description = "Juicy cherry tomatoes for salads and snacks."
        ),
        Product(
            id = "p10",
            name = "Cheddar Cheese",
            categoryId = "dairy",
            price = 4.79,
            unit = "8 oz",
            rating = 4.7,
            description = "Sharp cheddar cheese with a rich flavor."
        )
    )
}
