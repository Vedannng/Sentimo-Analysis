package com.example.sentimo_analysis;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class TensorHelper {

    public static FloatBuffer floatArrayToBuffer(float[] floatArray) {
        // Allocate a ByteBuffer with the required size (each float is 4 bytes)
        ByteBuffer byteBuffer = ByteBuffer.allocateDirect(floatArray.length * 4);
        byteBuffer.order(ByteOrder.nativeOrder());

        // Convert ByteBuffer to FloatBuffer
        FloatBuffer floatBuffer = byteBuffer.asFloatBuffer();
        floatBuffer.put(floatArray);
        floatBuffer.position(0);

        return floatBuffer;
    }
}
