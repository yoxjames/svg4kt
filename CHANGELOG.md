## 0.3.0 (Not Yet Released)
Well this is awkward... This release fixes a _lot_ of bugs. See below for the full list. Some bugs have minor binary compatibility ramifications, so I am doing this as a minor version release. 
### Bugs Fixed
* Strings passed as attribute values or as tag content is now XML escaped.
* Fixed type and attribute name on `image-rendering` property. This was completely wrong.
* Duration type attributes did not output `Infinte` as `indefinite` and could produce invalid `clock-value` outputs according to SVG spec. This has been corrected.
* `tspan { ... }` element now allows text via unary plus.
* Added `writing-mode`. It didn't exist due to an error. It exists now with correct typing.
* Add `text-top` to `AlignmentBaseline`, it was missing.
* Fixed type on `patternContentUnits` attribute. It was erroneously set to `Number` and not `PatternContentUnits`
* `PointerEvents.VisibleFull` has been renamed to `PointerEvents.VisibleFill` as that's the actual value. The value was also corrected.
* `TextOverflow.Ellipses` renamed to `TextOverflow.Ellipsis` and the string representation was corrected to match the SVG spec.
* `requiredExtensions` attribute is now a space separated list.
  * Interestingly this is actually incorrect on the MDN site and why this occurred. I should log an issue.
* Unsafe `refY` no longer sets `refX`.
* `c` Path Builder command no longer outputted as `C`
* `restart` attribute has the `Restart` type and not the `RepeatDur` type.
* `side` attribute no longer sets `slide` in the resulting SVG. 
* `Rotate.AutoReverse` string mapping was corrected from `rotate-reverse`
* Make no-op get on `xmlns` a compile time error. This could theoretically error at runtime if someone called it prior
* `href` property getter is now invalid at compile time (it is non-functional and should not be available)
* `rx` and `ry` getters can no longer be referenced at compile time.
* `operator` property getter for `FeMorphology` now cant be referenced at compile time.
* `PreserveAspectRatio` no longer includes an empty space after `alignment` if there's no `scale`. Avoids extra characters in generated SVGs
* `ClipPath.None` now actually implements `ClipPath`.
* PathCommand `Q` second param renamed from `x2` to `y1` to correctly match spec
* Properly expose the `SvgColor.Unsafe(...)` method. It is now in a public companion object and can be used statically. Prior to this change it wasn't really callable since it was a member of the `SvgColor` interface.
* Fixed docstring on `middle` for `AlignmentBaseline`
* Fixed docstring on `async` for `Decoding`
* Adjusted docstring on `CSS` for `AttributeType`
* Added convenience method for `cursor` with `CursorTypes` as a vararg
* `FontWeight` is now a `sealed interface`
* `FeDiffuseLighting` had the `ElementContainer.FeColorMatrix` context param
* `Symbol` had the `ElementContainer.Switch` context param
* `FeTurbulence` is now defined as a `FilterPrimativeElement` rather than a `LightSourceElement`
* `AnimateTransform` is now an `AnimationElement`
* Fixed docstring on `exponent` attribute
* Fixed docstring on `floodOpacity` attribute
* Fixed docstring on `height` attribute
* Fixed docstring on `in` attribute
* Fixed docstring on `font-family` attribute
* Fixed numerous docstring issues with the `fill` attribute
* Fixed docstring on `FetchPriority.Low`.
* Fixed docstring on `ImageRendering.OptimizeSpeed`
* Fixed docstring on `keyPoints` attribute
* Fixed file names for `KeyTimes` and `KeySplines`... They had been reversed.
* Fixed docstring on `pointsAtY`
* Removed stray `&` on `PaintOrder.Normal`
* Fixed docstring on `RefX.Value` to reflect the X axis and not the Y axis
* Adjusted docstring on `scale`
* Adjusted docstring on `slope`
* Fixed file names for `Target` and `TargetX` they had been reversed.
* Getter for `values` attribute can no longer be referenced at compile time.
* Fixed docstring on `TargetY`
* Fixed docstring on `Y` for `Rect` and `Svg`
* Fixed docstring for `Y1` attribute
* Fixed docstring for the `YChannelSelector` attribute
* Fixed docstring for the `UnicodeBidi` attribute
* Removed stray `*` on `stroke-miterlimit` attribute docstring
* Fixed docstring on `SvgColor.Hex.RGB`

## 0.2.0
* Added convenience functions for `fontSize` for `FontSize.Value` types.
  * `fontSize = FontSize.Value(12.none)` can now be written as `fontSize(12)` or `fontSize(12.none)`
* Added convenience constructor for `NumberOptionalNumber` removing the need to pass the second null.
  * `NumberOptionalNumber(12)` is now a valid call
  * This change was contributed by [Voidi](https://github.com/Voidi) (Tobias Wohlfarth) for his contribution!
* Bugfix: `filterUnits` attribute is no longer of type `FillRule` but instead is of type `FilterUnits` as it should be.
  * This change was contributed by [Voidi](https://github.com/Voidi) (Tobias Wohlfarth) for his contribution!

## 0.1.0
* Renamed library to svg4kt.
  * I want to ensure this library is distinct from the company SVG4K as there is absolutely no connection between the
    two.
* Bumped Kotlin to 2.4.0. 
* Added KDocs to SVG Elements.
* `SvgColor.Hex(...)` no longer takes a number. This was wrong from the beginning. SVG's hex colors are a format
  For instance `0x00111111` and `0x111111` are the same number but different colors. Therefore, you now must declare the
  format: `SvgColor.Hex.RGB(0x111111)` vs `SvgColor.Hex.RGBA(0x00111111)`
* Added an `Unsafe` color type as there are a _lot_ of color types, and I am not sure if I will ever support them all.
  Almost feels like that should be its own full library.
* Bumped Various Versions. 

## 0.1.0-alpha.3
* Removed `BasicShape` from `clipPath` attribute. This really feels like mixing the CSS and SVG spec to me and I want
  this library to be purely SVG. From what I can tell the SVG 1.1 spec only really supports FuncIRI notation.
* Added a `SvgColor` type and replaced the string typing on numerous attributes that use color.
* Added a `SvgPaint` type and used that on some attributes.
* Added a `SvgId` type to be used with `id` attributes and added lots of convenience methods to take care of id
  resources and url to ID resources. 

## 0.1.0-alpha.2 
* `get()` methods on svg attributes can no longer by called in Kotlin.
  * Previously they could throw. This should make it so that cannot happen if someone does this by mistake.
* Made `Url(...)`'s constructor public and added a convenience `url(...)` function to call the constructor as this
  matches SVG's url call quite well.
* Added convenience method to `repeatDur` so `repeatDur` can be called with a `Duration` (ex `repeatDur(10.seconds)`)
* Added convenience method to `dur` so `dur` can be called with a `Duration` (ex `dur(10.seconds)`)
* `DelayedTagConsumer` will now throw if you attempt to set elements after starting a child element.
  * This mirrors the behavior of `kotlinx-html` but I'll be honest that I don't like it.
  * Prior to this change attributes would simply disappear if they were after a child element.
  * This affects `svgString { ... }` and any `Appendable` SVG builder.
  * This does not affect DOM based builders