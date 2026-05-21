package com.kirankumarbathinoju.mvvm_clean_architecture.utils

/**
 * A generic class that holds a value with its loading status.
 * Used for wrapping data in the UI state to handle different states of an asynchronous operation.
 */
sealed class Resource<out T> {
    /**
     * Represents the loading state of an operation.
     */
    object Loading : Resource<Nothing>()

    /**
     * Represents the successful completion of an operation with data.
     * @param data The data returned by the operation.
     */
    data class Success<T>(val data: T) : Resource<T>()

    /**
     * Represents a failure in an operation with an error message.
     * @param message The error message describing the failure.
     */
    data class Error(val message: String) : Resource<Nothing>()
}