import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MarsRoverTest {

    @Test
    public void testInitialPosition() {
        // GIVEN
        MarsRover marsRover = new MarsRover();

        // WHEN
        marsRover.move("");

        // THEN
        assertEquals("0,0,N", marsRover.position());
    }

    @ParameterizedTest
    @CsvSource({"M,1","MM,2","MMMMMMMMMMM,1"})
    public void testMoveForward(String commande, String expected_y) {
        // GIVEN
        MarsRover marsRover = new MarsRover();

        // WHEN
        marsRover.move(commande);

        // THEN
        assertEquals("0," + expected_y + ",N", marsRover.position());
    }

    @ParameterizedTest
    @CsvSource({"R,E","RR,S","RRRR,N"})
    public void testRotateRight(String commande, String expected_orientation) {
        // GIVEN
        MarsRover marsRover = new MarsRover();

        // WHEN
        marsRover.move(commande);

        // THEN
        assertEquals("0," + "0," + expected_orientation, marsRover.position());
    }

    @ParameterizedTest
    @CsvSource({"L,O", "LL, S", "LLLL, N"})
    public void testRotateLeft(String commande, String expected_orientation) {
        // GIVEN
        MarsRover marsRover = new MarsRover();

        // WHEN
        marsRover.move(commande);

        // THEN
        assertEquals("0," + "0," + expected_orientation, marsRover.position());
    }

    @Test
    public void testRotateMove() {
        // GIVEN
        MarsRover marsRover = new MarsRover();

        // WHEN
        marsRover.move("LM");

        // THEN
        assertEquals("9,0,O", marsRover.position());
    }


}
