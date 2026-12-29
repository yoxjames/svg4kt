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
import dev.jamesyox.svg4kt.attr.SvgAttributeType
import dev.jamesyox.svg4kt.attr.set
import dev.jamesyox.svg4kt.attr.types.obj.SvgColor
import dev.jamesyox.svg4kt.attr.types.obj.SvgId
import dev.jamesyox.svg4kt.attr.types.obj.SvgPaint
import dev.jamesyox.svg4kt.attr.types.obj.Url
import dev.jamesyox.svg4kt.attr.types.obj.asUrl
import dev.jamesyox.svg4kt.meta.noGet
import dev.jamesyox.svg4kt.util.SetOnlyPropertyError

/**
 * The `fill` attribute has two different meanings. For shapes and text it's a presentation attribute that
 * defines the color (or any SVG paint servers like gradients or patterns) used to paint the element;
 * for animation it defines the final state of the animation.
 */
context(
    ac: AttributeConsumer,
    _: AttributeContainer.Fill.Presentational,
)
public var fill: SvgPaint
    @Deprecated(SetOnlyPropertyError, level = DeprecationLevel.ERROR)
    get() = noGet()
    set(value) {
        ac["fill"] = value
    }

/**
 * The `fill` attribute has two different meanings. For shapes and text it's a presentation attribute that
 * defines the color (or any SVG paint servers like gradients or patterns) used to paint the element;
 * for animation it defines the final state of the animation.
 *
 * Convenience function equivalent to:
 * ```kotlin
 * fill = SvgPaint.Color(color)
 * ```
 */
context(
    ac: AttributeConsumer,
    _: AttributeContainer.Fill.Presentational,
)
public fun fill(color: SvgColor) {
    fill = SvgPaint.Color(color)
}

/**
 * The `fill` attribute has two different meanings. For shapes and text it's a presentation attribute that
 * defines the color (or any SVG paint servers like gradients or patterns) used to paint the element;
 * for animation it defines the final state of the animation.
 *
 * Convenience function equivalent to:
 * ```kotlin
 * fill = SvgPaint.Color(url)
 * ```
 */
context(
    ac: AttributeConsumer,
    _: AttributeContainer.Fill.Presentational,
)
public fun fill(url: Url) {
    fill = SvgPaint.Url(url)
}

/**
 * The `fill` attribute has two different meanings. For shapes and text it's a presentation attribute that
 * defines the color (or any SVG paint servers like gradients or patterns) used to paint the element;
 * for animation it defines the final state of the animation.
 *
 * Convenience function equivalent to:
 * ```kotlin
 * fill = SvgPaint.Url(id.asUrl())
 * ```
 */
context(
    ac: AttributeConsumer,
    _: AttributeContainer.Fill.Presentational,
)
public fun fill(id: SvgId) {
    fill(id.asUrl())
}

/**
 * The `fill` attribute has two different meanings. For shapes and text it's a presentation attribute that
 * defines the color (or any SVG paint servers like gradients or patterns) used to paint the element;
 * for animation it defines the final state of the animation.
 */
context(
    ac: AttributeConsumer,
    _: AttributeContainer.Fill.Unsafe
)
public var fill: String
    @Deprecated(SetOnlyPropertyError, level = DeprecationLevel.ERROR)
    get() = noGet()
    set(value) {
        ac["fill"] = value
    }

/**
 * The `fill` attribute has two different meanings. For shapes and text it's a presentation attribute that
 * defines the color (or any SVG paint servers like gradients or patterns) used to paint the element;
 * for animation it defines the final state of the animation.
 *
 * Convenience functional equivalent to:
 * ```kotlin
 * fill = SvgPaint.Color(color)
 * ```
 */
context(
    ac: AttributeConsumer,
    _: AttributeContainer.Fill.Unsafe,
)
public fun fill(color: SvgColor) {
    fill = SvgPaint.Color(color).svgString
}

/**
 * The `fill` attribute has two different meanings. For shapes and text it's a presentation attribute that
 * defines the color (or any SVG paint servers like gradients or patterns) used to paint the element;
 * for animation it defines the final state of the animation.
 *
 * ```kotlin
 * fill = SvgPaint.Color(url)
 * ```
 */
context(
    ac: AttributeConsumer,
    _: AttributeContainer.Fill.Unsafe,
)
public fun fill(url: Url) {
    fill = SvgPaint.Url(url).svgString
}

/**
 * The `fill` attribute has two different meanings. For shapes and text it's a presentation attribute that
 * defines the color (or any SVG paint servers like gradients or patterns) used to paint the element;
 * for animation it defines the final state of the animation.
 *
 * Convenience method to set [fill] to a [Url] representing an id. For example: `id = url(#myId)`
 */
context(
    ac: AttributeConsumer,
    _: AttributeContainer.Fill.Unsafe,
)
public fun fill(id: SvgId) {
    fill(id.asUrl())
}

/**
 * Final state of the animation
 */
context(
    ac: AttributeConsumer,
    _: AttributeContainer.Fill.Animation,
)
public var fill: FinalState
    @Deprecated(SetOnlyPropertyError, level = DeprecationLevel.ERROR)
    get() = noGet()
    set(value) {
        ac["fill"] = value
    }

public enum class FinalState(
    override val svgString: String,
) : SvgAttributeType {
    /**
     * Keep the state of the last animation frame
     */
    Freeze("freeze"),

    /**
     * Keep the state of the first animation frame
     */
    Remove("remove"),
}
