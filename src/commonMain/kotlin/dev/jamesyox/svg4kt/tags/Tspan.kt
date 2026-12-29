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

package dev.jamesyox.svg4kt.tags

import dev.jamesyox.svg4kt.SvgTag
import dev.jamesyox.svg4kt.SvgTagDSL
import dev.jamesyox.svg4kt.TagConsumer
import dev.jamesyox.svg4kt.attr.AttributeConsumer
import dev.jamesyox.svg4kt.attr.AttributeContainer
import dev.jamesyox.svg4kt.consumeTag
import dev.jamesyox.svg4kt.tags.categories.category.TextContentChildElement
import dev.jamesyox.svg4kt.tags.categories.category.TextContentElement
import dev.jamesyox.svg4kt.tags.categories.container.DescriptiveElementContainer
import dev.jamesyox.svg4kt.tags.categories.container.ElementContainer
import dev.jamesyox.svg4kt.tags.categories.container.TextContentContainer
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

public data object Tspan :
    SvgTag,
    TextContentElement,
    TextContentContainer,
    TextContentChildElement,
    DescriptiveElementContainer,
    ElementContainer.A,
    ElementContainer.Animate,
    ElementContainer.Set,
    ElementContainer.Tspan,
    AttributeContainer.AlignmentBaseline,
    AttributeContainer.BaselineShift,
    AttributeContainer.Direction,
    AttributeContainer.DominantBaseline,
    AttributeContainer.Fill.Presentational,
    AttributeContainer.FillOpacity,
    AttributeContainer.FillRule,
    AttributeContainer.FontFamily,
    AttributeContainer.FontSize,
    AttributeContainer.FontSizeAdjust,
    AttributeContainer.FontStyle,
    AttributeContainer.FontVariant,
    AttributeContainer.FontWeight,
    AttributeContainer.LengthAdjust,
    AttributeContainer.LetterSpacing,
    AttributeContainer.Opacity,
    AttributeContainer.PaintOrder,
    AttributeContainer.PointerEvents,
    AttributeContainer.RequiredExtensions,
    AttributeContainer.Stroke,
    AttributeContainer.StrokeDasharray,
    AttributeContainer.StrokeDashoffset,
    AttributeContainer.StrokeLinecap,
    AttributeContainer.StrokeLinejoin,
    AttributeContainer.StrokeMiterlimit,
    AttributeContainer.StrokeOpacity,
    AttributeContainer.StrokeWidth,
    AttributeContainer.SystemLanguage,
    AttributeContainer.TextAnchor,
    AttributeContainer.TextDecoration,
    AttributeContainer.TextOverflow,
    AttributeContainer.TextLength,
    AttributeContainer.UnicodeBidi,
    AttributeContainer.VectorEffect,
    AttributeContainer.Visibility,
    AttributeContainer.WhiteSpace,
    AttributeContainer.WordSpacing {
    override val tagName: String = "tspan"
}

/**
 * The `<tspan>` SVG element defines a subtext within a [text] element or another `<tspan>` element.
 * It allows for adjustment of the style and/or position of that subtext as needed.
 */
@IgnorableReturnValue
context(_: TagConsumer<T>, _: ElementContainer.Tspan)
public fun <T> tspan(content: context(AttributeConsumer, @SvgTagDSL Tspan) () -> Unit): T {
    contract {
        callsInPlace(content, InvocationKind.EXACTLY_ONCE)
    }
    return consumeTag(tag = Tspan, content = content)
}
