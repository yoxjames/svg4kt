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
import dev.jamesyox.svg4kt.attr.svgString
import dev.jamesyox.svg4kt.attr.types.obj.LengthOrPercentage
import dev.jamesyox.svg4kt.meta.noGet
import dev.jamesyox.svg4kt.tags.FeDropShadow
import dev.jamesyox.svg4kt.tags.FeOffset
import dev.jamesyox.svg4kt.tags.Text
import dev.jamesyox.svg4kt.tags.Tspan
import dev.jamesyox.svg4kt.util.SetOnlyPropertyError

/**
 * For [FeDropShadow], [dy] defines the y offset of the dropped shadow. The unit used to resolve the value of the
 * attribute is set by the [primitiveUnits] attribute of the [dev.jamesyox.svg4kt.tags.Filter] element.
 */
context(
    ac: AttributeConsumer,
    _: FeDropShadow
)
public var dy: Number
    @Deprecated(SetOnlyPropertyError, level = DeprecationLevel.ERROR)
    get() = noGet()
    set(value) {
        ac["dy"] = value.svgString
    }

/**
 * For [FeOffset], [dy] defines the y offset of the filter input graphic. The unit used to resolve the value of the
 * attribute is set by the [primitiveUnits] attribute of the [dev.jamesyox.svg4kt.tags.Filter] element.
 */
context(
    ac: AttributeConsumer,
    _: FeOffset
)
public var dy: Number
    @Deprecated(SetOnlyPropertyError, level = DeprecationLevel.ERROR)
    get() = noGet()
    set(value) {
        ac["dy"] = value.svgString
    }

/**
 * For [Text], if it contains a single value, [dy] defines a shift along the y-axis for all glyphs.
 *
 * If there are multiple values, dy defines a shift along the y-axis for each individual glyph relative to the preceding
 * glyph. If there are less values than glyphs, the remaining glyphs use a value of 0. If there are more values than
 * glyphs, extra values are ignored.
 */
context(
    ac: AttributeConsumer,
    _: Text
)
public var dy: LengthOrPercentage
    @Deprecated(SetOnlyPropertyError, level = DeprecationLevel.ERROR)
    get() = noGet()
    set(value) {
        ac["dy"] = value.svgString
    }

/**
 * For [Tspan], if it contains a single value, [dy] defines a shift along the y-axis for all alternate glyph.
 *
 * If there are multiple values, [dy] defines a shift along the y-axis for each individual glyph relative to the preceding
 * glyph. If there are less values than glyphs, the remaining glyphs use a value of 0. If there are more values than
 * glyphs, extra values are ignored.
 */
context(
    ac: AttributeConsumer,
    _: Tspan
)
public var dy: LengthOrPercentage
    @Deprecated(SetOnlyPropertyError, level = DeprecationLevel.ERROR)
    get() = noGet()
    set(value) {
        ac["dy"] = value.svgString
    }
