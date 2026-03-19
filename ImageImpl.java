package com.cherepanov.diplom.image;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class ImageImpl {

    Logger LOG = LoggerFactory.getLogger(ImageImpl.class);

    private int width;
    private int height;
    private int[][] imagePixels;
    private List<List<Integer>> imageCells = new ArrayList<>();

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }
}
