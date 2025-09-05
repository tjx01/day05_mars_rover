package com.afs.tdd;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


class DemoTest {
    @Test
    public void should_return_x_1_y_2_N_when_x_1_y_1_move_N(){
        // given
        String command = "M";
        // when
        MarsRover marsRover = new MarsRover(1,1,"N");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,2,"N");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_0_S_when_x_1_y_1_move_S(){
        // given
        String command = "M";
        // when
        MarsRover marsRover = new MarsRover(1,1,"S");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,0,"S");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_0_y_1_W_when_x_1_y_1_move_W(){
        // given
        String command = "M";
        // when
        MarsRover marsRover = new MarsRover(1,1,"W");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(0,1,"W");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_2_y_1_S_when_x_1_y_1_move_E(){
        // given
        String command = "M";
        // when
        MarsRover marsRover = new MarsRover(1,1,"E");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(2,1,"E");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_1_W_when_x_1_y_1_left_N(){
        // given
        String command = "L";
        // when
        MarsRover marsRover = new MarsRover(1,1,"N");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,1,"W");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_1_N_when_x_1_y_1_left_E(){
        // given
        String command = "L";
        // when
        MarsRover marsRover = new MarsRover(1,1,"E");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,1,"N");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_1_E_when_x_1_y_1_left_S(){
        // given
        String command = "L";
        // when
        MarsRover marsRover = new MarsRover(1,1,"S");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,1,"E");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_1_S_when_x_1_y_1_left_W(){
        // given
        String command = "L";
        // when
        MarsRover marsRover = new MarsRover(1,1,"W");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,1,"S");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_1_E_when_x_1_y_1_right_N(){
        // given
        String command = "R";
        // when
        MarsRover marsRover = new MarsRover(1,1,"N");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,1,"E");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_1_S_when_x_1_y_1_right_E(){
        // given
        String command = "R";
        // when
        MarsRover marsRover = new MarsRover(1,1,"E");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,1,"S");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_1_W_when_x_1_y_1_right_S(){
        // given
        String command = "R";
        // when
        MarsRover marsRover = new MarsRover(1,1,"S");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,1,"W");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_1_N_when_x_1_y_1_right_W(){
        // given
        String command = "R";
        // when
        MarsRover marsRover = new MarsRover(1,1,"W");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,1,"N");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_0_N_when_x_1_y_1_back_N(){
        // given
        String command = "B";
        // when
        MarsRover marsRover = new MarsRover(1,1,"N");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1,0,"N");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }

    @Test
    public void should_return_x_1_y_2_S_when_x_1_y_1_back_S() {
        // given
        String command = "B";
        // when
        MarsRover marsRover = new MarsRover(1, 1, "S");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(1, 2, "S");
        // then
        assertEquals(marsRoverResult.x, marsRover.x);
        assertEquals(marsRoverResult.y, marsRover.y);
        assertEquals(marsRoverResult.direction, marsRover.direction);
    }

    @Test
    public void should_return_x_2_y_1_W_when_x_1_y_1_back_W() {
        // given
        String command = "B";
        // when
        MarsRover marsRover = new MarsRover(1, 1, "W");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(2, 1, "W");
        // then
        assertEquals(marsRoverResult.x, marsRover.x);
        assertEquals(marsRoverResult.y, marsRover.y);
        assertEquals(marsRoverResult.direction, marsRover.direction);
    }

    @Test
    public void should_return_x_0_y_1_E_when_x_1_y_1_back_E() {
        // given
        String command = "B";
        // when
        MarsRover marsRover = new MarsRover(1, 1, "E");
        marsRover.move(command);
        MarsRover marsRoverResult = new MarsRover(0, 1, "E");
        // then
        assertEquals(marsRoverResult.x, marsRover.x);
        assertEquals(marsRoverResult.y, marsRover.y);
        assertEquals(marsRoverResult.direction, marsRover.direction);
    }

    @Test
    public void should_return_x_3_y_1_E_when_x_1_y_1_batch_N(){
        // given
        List<String> commands = Arrays.asList("R","M","M");
        // when
        MarsRover marsRover = new MarsRover(1,1,"N");
        marsRover.batchMove(commands);
        MarsRover marsRoverResult = new MarsRover(3,1,"E");
        // then
        assertEquals(marsRoverResult.x,marsRover.x);
        assertEquals(marsRoverResult.y,marsRover.y);
        assertEquals(marsRoverResult.direction,marsRover.direction);
    }
}
