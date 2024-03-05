package model;

import org.junit.jupiter.api.Test;

import static model.NoteLength.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NoteLengthTest {
    @Test
    public void TestGetValue() {
        assertEquals(1, WHOLE.getValue());
        assertEquals(4, DOTTED_QUARTER.getValue());
        assertEquals(2, DOTTED_HALF.getValue());
        assertEquals(6, DOTTED_EIGHTH.getValue());
        assertEquals(3, HALF.getValue());
        assertEquals(7, EIGHTH.getValue());
        assertEquals(5, QUARTER.getValue());
        assertEquals(8, SIXTEENTH.getValue());
    }

    @Test
    public void TestValueOf() {
        assertEquals(WHOLE, valueOf(1));
        assertEquals(DOTTED_QUARTER, valueOf(4));
        assertEquals(DOTTED_HALF, valueOf(2));
        assertEquals(DOTTED_EIGHTH, valueOf(6));
        assertEquals(HALF, valueOf(3));
        assertEquals(EIGHTH, valueOf(7));
        assertEquals(QUARTER, valueOf(5));
        assertEquals(SIXTEENTH, valueOf(8));
    }
}
