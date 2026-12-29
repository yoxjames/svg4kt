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
import dev.jamesyox.svg4kt.tags.categories.category.FilterPrimitiveElement
import dev.jamesyox.svg4kt.tags.categories.container.ElementContainer
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

public data object FeComposite :
    SvgTag,
    FilterPrimitiveElement,
    ElementContainer.FeFuncA,
    ElementContainer.FeFuncR,
    ElementContainer.FeFuncB,
    ElementContainer.FeFuncG,
    AttributeContainer.ColorInterpolationFilters,
    AttributeContainer.Height,
    AttributeContainer.In,
    AttributeContainer.K1,
    AttributeContainer.K2,
    AttributeContainer.K3,
    AttributeContainer.K4,
    AttributeContainer.Result,
    AttributeContainer.Width,
    AttributeContainer.X {
    override val tagName: String = "feComposite"
}

/**
 * The `<feComposite>` SVG filter primitive performs the combination of two input images pixel-wise in image space
 * using one of the Porter-Duff compositing operations: over, in, atop, out, xor, lighter, or arithmetic.
 *
 * Like other filter primitives, it handles color components in the linearRGB color space by default.
 * You can use [dev.jamesyox.svg4kt.attr.attrs.colorInterpolationFilters] to use sRGB instead.
 */
@IgnorableReturnValue
context(_: TagConsumer<T>, _: ElementContainer.FeComposite)
public fun <T> feComposite(content: context(AttributeConsumer, @SvgTagDSL FeComposite) () -> Unit): T {
    contract {
        callsInPlace(content, InvocationKind.EXACTLY_ONCE)
    }
    return consumeTag(tag = FeComposite, content = content)
}
