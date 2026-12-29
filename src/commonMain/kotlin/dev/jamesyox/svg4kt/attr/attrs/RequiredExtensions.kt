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

package dev.jamesyox.svg4kt.attr.attrs

import dev.jamesyox.svg4kt.attr.AttributeConsumer
import dev.jamesyox.svg4kt.attr.AttributeContainer
import dev.jamesyox.svg4kt.attr.svgString
import dev.jamesyox.svg4kt.meta.noGet
import dev.jamesyox.svg4kt.util.SetOnlyPropertyError

// TODO: Weakly typed. Not sure if we really need to focus on this though.

/**
 * The `requiredExtensions` SVG conditional processing attribute is a list of space-separated URL values each
 * referencing a language extension. Language extensions are extended capabilities that go beyond those defined by
 * standard browser specifications.

The value is a space-separated list of URL references identifying the required extensions. If all of the named
extensions in the list are supported by the user agent, the element is rendered as usual. If attribute is present
but the value is an empty string, or if any of the extensions are not supported by the browser, the browser will
skip the element, along with all its descendants, not rendering it.
 */
context(
    ac: AttributeConsumer,
    _: AttributeContainer.RequiredExtensions
)
public var requiredExtensions: List<String>
    @Deprecated(SetOnlyPropertyError, level = DeprecationLevel.ERROR)
    get() = noGet()
    set(value) {
        ac["requiredExtensions"] = value.svgString(" ")
    }
