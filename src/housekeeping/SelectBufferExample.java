package housekeeping;

import java.nio.IntBuffer;

import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.GLEventListener;

public class SelectBufferExample implements GLEventListener {
	
    @Override
    public void init(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2();

        // Allocate an IntBuffer for selection
        int bufferSize = 512; // Adjust size based on the complexity of your scene
        
        IntBuffer selectBuffer = IntBuffer.allocate(bufferSize);

        // Pass the buffer to OpenGL
        gl.glSelectBuffer(bufferSize, selectBuffer);

        System.out.println("Select buffer initialized.");
    }

    @Override
    public void display(GLAutoDrawable drawable) {
        // Render and perform selection logic
    }

    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {}

    @Override
    public void dispose(GLAutoDrawable drawable) {}
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        System.out.println("Select buffer initialized.");
	}
	
}
