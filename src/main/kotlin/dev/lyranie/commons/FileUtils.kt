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

import java.io.File
import java.io.RandomAccessFile

object FileUtils {
    var activeReader: RandomAccessFile? = null
    var readPointer: Long = 0

    var activeWriter: RandomAccessFile? = null
    var writePointer: Long = 0

    var file: File? = null
        set(value) {
            field = value
            writePointer = value?.length() ?: 0
        }
}

fun <T> reader(block: RandomAccessFile.() -> T): T = reader(FileUtils.file, block)
fun <T> writer(block: RandomAccessFile.() -> T): T = writer(FileUtils.file, block)

fun <T> reader(file: File?, block: RandomAccessFile.() -> T): T {
    if (FileUtils.activeReader != null) {
        return block(FileUtils.activeReader!!)
    }

    val reader = RandomAccessFile(file, "r")
    reader.seek(FileUtils.readPointer)
    FileUtils.activeReader = reader

    var finalPointer = FileUtils.readPointer
    val value = reader.use {
        val result = block(reader)

        finalPointer = reader.filePointer
        result
    }

    FileUtils.readPointer = finalPointer
    FileUtils.activeReader = null

    return value
}

fun <T> writer(file: File?, block: RandomAccessFile.() -> T): T {
    if (FileUtils.activeWriter != null) {
        return block(FileUtils.activeWriter!!)
    }

    val writer = RandomAccessFile(file, "rw")
    writer.seek(FileUtils.writePointer)
    FileUtils.activeWriter = writer

    var finalPointer = FileUtils.writePointer
    val value = writer.use {
        val result = block(writer)

        finalPointer = writer.filePointer
        result
    }

    FileUtils.writePointer = finalPointer
    FileUtils.activeWriter = null

    return value
}
