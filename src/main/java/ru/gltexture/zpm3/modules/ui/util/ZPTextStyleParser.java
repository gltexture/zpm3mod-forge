/*
 *
 *  * zpm3forge
 *  * Copyright (C) 2026 gltexture
 *  *
 *  * This program is free software: you can redistribute it and/or modify
 *  * it under the terms of the GNU General Public License as published by
 *  * the Free Software Foundation, either version 3 of the License, or
 *  * (at your option) any later version.
 *  *
 *  * This program is distributed in the hope that it will be useful,
 *  * but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 *  * GNU General Public License for more details.
 *  *
 *  * You should have received a copy of the GNU General Public License
 *  * along with this program. If not, see <https://www.gnu.org/licenses/>.
 *
 */

package ru.gltexture.zpm3.modules.ui.util;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TEMP
@Deprecated(forRemoval = true)
public final class ZPTextStyleParser {
    /*
    private static final Pattern COLOR_PATTERN = Pattern.compile("<color:#([0-9a-fA-F]{6})>(.*?)</color>");
    private static final Pattern BOLD_PATTERN = Pattern.compile("<bold>(.*?)</bold>");
    private static final Pattern ITALIC_PATTERN = Pattern.compile("<italic>(.*?)</italic>");

    private ZPTextStyleParser() {
    }

    public static @NotNull Component parse(@NotNull String text) {
        final List<StyledText> styledTexts = new ArrayList<>() {{ add(new StyledText(text)); }};
        while (ZPTextStyleParser.color(styledTexts)) {
        }
    }

    public static @NotNull Component color(@NotNull List<Component> textList) {
        final MutableComponent result = Component.empty();
        textList.forEach(styledText -> {
            String text = styledText.getString();
            int currentIndex = 0;
            final Matcher matcher = ZPTextStyleParser.COLOR_PATTERN.matcher(text);
            while (matcher.find()) {
                if (matcher.start() > currentIndex) {
                    result.append(Component.literal(text.substring(currentIndex, matcher.start())));
                }
                final int rgb = Integer.parseInt(matcher.group(1), 16);
                result.append(Component.literal(matcher.group(2)).withStyle(style -> style.withColor(rgb)));
                currentIndex = matcher.end();
            }
            if (currentIndex < text.length()) {
                result.append(Component.literal(text.substring(currentIndex)));
            }
            result.append(ZPTextStyleParser.color(styledText.getSiblings()));
        });
        return result;
    }

    private static @NotNull Component bold(@NotNull MutableComponent text) {
        text.getSiblings().forEach(sibling -> {

        });
        int currentIndex = 0;
        final Matcher matcher = ZPTextStyleParser.BOLD_PATTERN.matcher(text);
        while (matcher.find()) {
            if (matcher.start() > currentIndex) {
                result.append(Component.literal(text.substring(currentIndex, matcher.start())));
            }
            result.append(Component.literal(matcher.group(2)).withStyle(style -> style.withBold(true)));
            currentIndex = matcher.end();
        }
        if (currentIndex < text.length()) {
            result.append(Component.literal(text.substring(currentIndex)));
        }
        return result;
    }

    private static @NotNull Component italic(@NotNull MutableComponent text) {
        int currentIndex = 0;
        final Matcher matcher = ZPTextStyleParser.BOLD_PATTERN.matcher(text);
        while (matcher.find()) {
            if (matcher.start() > currentIndex) {
                result.append(Component.literal(text.substring(currentIndex, matcher.start())));
            }
            result.append(Component.literal(matcher.group(2)).withStyle(style -> style.withItalic(true)));
            currentIndex = matcher.end();
        }
        if (currentIndex < text.length()) {
            result.append(Component.literal(text.substring(currentIndex)));
        }
        return result;
    }

    public static class StyledText {
        public enum Style {
            BOLD,
            ITALIC
        }

        private final Set<Style> styles;
        private int color;
        private final String text;

        public StyledText(String text) {
            this.styles = new HashSet<>();
            this.color = 0xffffff;
            this.text = text;
        }

        public String getText() {
            return this.text;
        }

        public Set<Style> getStyles() {
            return this.styles;
        }

        public StyledText addStyle(Style style) {
            this.styles.add(style);
            return this;
        }

        public StyledText setColor(int color) {
            this.color = color;
            return this;
        }

        public int getColor() {
            return this.color;
        }
    }
     */
}