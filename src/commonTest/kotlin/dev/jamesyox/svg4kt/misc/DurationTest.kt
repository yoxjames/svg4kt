/*
 * Copyright 2026 James Yox
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package dev.jamesyox.svg4kt.misc

import dev.jamesyox.svg4kt.attr.svgString
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

class DurationTest {
    @Test
    fun testSmallSeconds() {
        val expected = "3s"
        val actual = 3.seconds.svgString
        assertEquals(expected, actual)
    }

    @Test
    fun testLargeMilliseconds() {
        val expected = "111.152s"
        val actual = 111152.milliseconds.svgString
        assertEquals(expected, actual)
    }

    @Test
    fun testInfinite() {
        val expected = "indefinite"
        val actual = Duration.INFINITE.svgString
        assertEquals(expected, actual)
    }

    @Test
    fun testMinutes() {
        val expected = "60s"
        val actual = 1.minutes.svgString
        assertEquals(expected, actual)
    }
}
