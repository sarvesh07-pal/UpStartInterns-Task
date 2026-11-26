# Task 3 - Inventory Management System

## Project Description

A Java-based Inventory Management System that stores and manages items using the Java Collections API.

## Technologies Used

- Java
- HashMap
- ArrayList
- Comparator
- Collections API

## Features

1. Add inventory items.
2. Display all inventory items.
3. Search items using item code.
4. Sort items by name.
5. Sort items by price.
6. Sort items by quantity.
7. Generate a low-stock report.

## Project Structure

- Item.java - Stores item details.
- Inventory.java - Handles inventory operations.
- InventoryDemo.java - Runs and tests the application.

## Data Structure Decision

HashMap<Integer, Item> is used to store inventory items.
The item code acts as the unique key, making item lookup efficient.

ArrayList is used to create a sortable list of inventory items.
Comparator is used to sort items by name, price, and quantity.

## Low Stock Report

The application identifies items whose quantity is less than or equal to the given threshold.

## How to Run

Compile:
javac Item.java Inventory.java InventoryDemo.java

Run:
java InventoryDemo
