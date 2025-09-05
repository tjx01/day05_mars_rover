package com.afs.tdd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


class DemoTest {
    @Test
    public void should_return_x_1_y_2_N_when_x_1_y_1_move_N(){
        // given
        char command = 'M';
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
        char command = 'M';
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

    }
    @Test
    public void should_return_x_2_y_1_S_when_x_1_y_1_move_E(){

    }
    @Test
    public void should_return_x_1_y_1_W_when_x_1_y_1_left_N(){

    }
    @Test
    public void should_return_x_1_y_1_N_when_x_1_y_1_left_E(){

    }
    @Test
    public void should_return_x_1_y_1_E_when_x_1_y_1_left_S(){

    }
    @Test
    public void should_return_x_1_y_1_S_when_x_1_y_1_left_W(){

    }
    @Test
    public void should_return_x_1_y_1_E_when_x_1_y_1_right_N(){

    }
    @Test
    public void should_return_x_1_y_1_S_when_x_1_y_1_right_E(){

    }
    @Test
    public void should_return_x_1_y_1_W_when_x_1_y_1_right_S(){

    }
    @Test
    public void should_return_x_1_y_1_N_when_x_1_y_1_right_W(){

    }
}
