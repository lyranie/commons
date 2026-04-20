/*
 * Copyright (c) 2026 lyranie
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package dev.lyranie.commons

import org.apache.logging.log4j.LogManager

inline fun <reified T : Any> info(message: Any, throwable: Throwable? = null) =
    LogManager.getLogger(T::class.simpleName).info(message, throwable)

inline fun <reified T : Any> info(message: String, vararg parameters: Any?) =
    LogManager.getLogger(T::class.simpleName).info(message, *parameters)

inline fun <reified T : Any> warn(message: Any, throwable: Throwable? = null) =
    LogManager.getLogger(T::class.simpleName).warn(message, throwable)

inline fun <reified T : Any> warn(message: String, vararg parameters: Any?) =
    LogManager.getLogger(T::class.simpleName).warn(message, *parameters)

inline fun <reified T : Any> error(message: Any, throwable: Throwable? = null) =
    LogManager.getLogger(T::class.simpleName).error(message, throwable)

inline fun <reified T : Any> error(message: String, vararg parameters: Any?) =
    LogManager.getLogger(T::class.simpleName).error(message, *parameters)

inline fun <reified T : Any> fatal(message: Any, throwable: Throwable? = null) =
    LogManager.getLogger(T::class.simpleName).fatal(message, throwable)

inline fun <reified T : Any> fatal(message: String, vararg parameters: Any?) =
    LogManager.getLogger(T::class.simpleName).fatal(message, *parameters)

inline fun <reified T : Any> debug(message: Any, throwable: Throwable? = null) =
    LogManager.getLogger(T::class.simpleName).debug(message, throwable)

inline fun <reified T : Any> debug(message: String, vararg parameters: Any?) =
    LogManager.getLogger(T::class.simpleName).debug(message, *parameters)
