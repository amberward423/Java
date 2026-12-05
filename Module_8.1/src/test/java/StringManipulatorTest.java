import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringManipulatorTest {

    @Test
    void canConcatenate(){
        StringManipulator stringManipulator = new StringManipulator();
        assertEquals("Hello world" ,stringManipulator.concatenate("Hello ", "world"));

    }

    @Test
    void findLength(){
        StringManipulator stringManipulator = new StringManipulator();
        assertEquals(5 ,stringManipulator.findLength("Hello"));

    }

    @Test
    void convertToUpperCase(){
        StringManipulator stringManipulator = new StringManipulator();
        assertEquals("HELLO" ,stringManipulator.convertToUpperCase("Hello"));

    }
    @Test
    void convertToLowerCase(){
        StringManipulator stringManipulator = new StringManipulator();
        assertEquals("hello" ,stringManipulator.convertToLowerCase("Hello"));
    }

    @Test
    void containsSubstring(){
        StringManipulator stringManipulator = new StringManipulator();
        assertEquals(true ,stringManipulator.containsSubstring("Hello world", "world"));
    }
    @Test
    void containsSubstring2(){
        StringManipulator stringManipulator = new StringManipulator();
        assertEquals(false ,stringManipulator.containsSubstring("Hello world", "pizza"));
    }

}
