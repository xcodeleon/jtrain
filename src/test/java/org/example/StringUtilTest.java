package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilTest {

    @Test
    @DisplayName("Разворот букв с сохранением позиций цифр, пробелов и специальных символов")
    void shouldReverseLetters_KeepingNonLettersPositions_whenTypicalInput() {

        String input = "J@va the be$t!123";

        String expected = "t@eb eht av$J!123";

        String actual = StringUtil.reverseLetter(input);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Должен возвращать пустую строку")
    void shouldReturnEmptyString_whenInputIsEmpty() {

        String expected = "";

        assertEquals(expected, StringUtil.reverseLetter(""));
    }

    @Test
    @DisplayName("Должен возвращать единственную букву без изменений")
    void shouldKeepSingleLetterUnchanged_whenInputIsOneLetter() {

        String expected = "a";

        assertEquals(expected, StringUtil.reverseLetter("a"));
    }

    @Test
    @DisplayName("Строка без букв должна остаться без изменений")
    void shouldKeepStringUnchanged_whenInputContainsNoLetters() {

        String expected = "123 !@#";

        assertEquals(expected, StringUtil.reverseLetter("123 !@#"));
    }

    @Test
    @DisplayName("Строка только из букв должна быть перевернута")
    void shouldReverseAllLetters_whenInputContainsOnlyLetters() {

        String expected = "abcd";

        assertEquals(expected, StringUtil.reverseLetter("dcba"));

    }

    @Test
    @DisplayName("Небуквенные символы по краям и в середине остаются на своих местах")
    void shouldKeepNonLettersInPlace_whenTheyAppearAtBothEndsAndInTheMiddle() {

        String input = "!BHuhg78hgh87?";
        String expected = "!hghgh78uHB87?";

        assertEquals(expected, StringUtil.reverseLetter(input));

    }

    @Test
    @DisplayName("Регистр букв должен сохраняться при их перестановке")
    void shouldPreserveCase_whenLettersAreSwapped() {

        String input = "!BHuhgФФ78hgЮЮЮh87?";
        String expected = "!hЮЮЮghФ78ФghuHB87?";

        assertEquals(expected, StringUtil.reverseLetter(input));

    }

    @Test
    @DisplayName("Должен выбрасывать NullPointerException при передаче null")
    void shouldThrowNullPointerException_whenInputIsNull() {

        String input = null;

        assertThrows(NullPointerException.class, () -> StringUtil.reverseLetter(input));
    }
}
