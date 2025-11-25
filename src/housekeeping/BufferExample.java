package housekeeping;

import java.nio.FloatBuffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class BufferExample {
	
    public static void main(String[] args) {
        // Create a FloatBuffer using java.nio
        FloatBuffer floatBuffer = ByteBuffer.allocateDirect(16 * Float.BYTES)
                                            .order(ByteOrder.nativeOrder())
                                            .asFloatBuffer();

        // Add data to the buffer
        floatBuffer.put(1.0f);
        floatBuffer.put(2.0f);
        floatBuffer.flip(); // Prepare for reading

        // Print buffer contents
        while (floatBuffer.hasRemaining()) {
            System.out.println(floatBuffer.get());
        }
    }
    
    
}
