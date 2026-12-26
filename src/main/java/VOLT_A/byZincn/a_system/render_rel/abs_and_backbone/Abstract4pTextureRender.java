package VOLT_A.byZincn.a_system.render_rel.abs_and_backbone;

import java.nio.FloatBuffer;

import VOLT_A.byZincn.a_system.image_rel.TextureLoader;
import org.lwjgl.BufferUtils;
import static org.lwjgl.opengl.GL33.*;


public abstract class Abstract4pTextureRender implements RenderModule {

    //openGl object
    protected int vao;
    protected int vbo;
    protected int shaderProgram;
    //shader uniform
    protected int textureUniform;

    //vertex configuration
    protected static final int VERTEX_COUNT = 4;
    protected static final int FLOATS_PER_VERTEX = 4;
    protected static final int VERTEX_FLOAT_COUNT =
            VERTEX_COUNT * FLOATS_PER_VERTEX;

    // Reusable vertex buffer
    private FloatBuffer vertexBuffer;

    //vertex shader
    private static final String VERTEX_SHADER = """
            #version 330 core

            layout (location = 0) in vec2 aPos;
            layout (location = 1) in vec2 aTexCoord;

            out vec2 TexCoord;

            void main() {
                gl_Position = vec4(aPos, 0.0, 1.0);
                TexCoord = aTexCoord;
            }
            """;

    // Fragment Shader
    private static final String FRAGMENT_SHADER = """
            #version 330 core

            in vec2 TexCoord;
            out vec4 FragColor;

            uniform sampler2D textureSampler;

            void main() {
                FragColor = texture(textureSampler, TexCoord);
            }
            """;

    //init
    @Override
    public void init(){
        shaderProgram = createShaderProgram();

        vao = glGenVertexArrays();
        vbo = glGenBuffers();

        vertexBuffer = BufferUtils.createFloatBuffer(
                VERTEX_FLOAT_COUNT
        );

        glBindVertexArray(vao);
        glBindBuffer(GL_ARRAY_BUFFER, vbo);

        glBufferData(
                GL_ARRAY_BUFFER,
                VERTEX_COUNT * VERTEX_FLOAT_COUNT * Float.BYTES,
                GL_DYNAMIC_DRAW
        );

        // Position
        glVertexAttribPointer(
                0,
                2,
                GL_FLOAT,
                false,
                VERTEX_FLOAT_COUNT * Float.BYTES,
                0L
        );
        glEnableVertexAttribArray(0);

        // Texture coordinates
        glVertexAttribPointer(
                1,
                2,
                GL_FLOAT,
                false,
                VERTEX_FLOAT_COUNT * Float.BYTES,
                2L * Float.BYTES
        );

        glEnableVertexAttribArray(1);

        glBindBuffer(GL_ARRAY_BUFFER, 0);
        glBindVertexArray(0);

        textureUniform = glGetUniformLocation(
                shaderProgram,
                "textureSampler"
        );

        // Alpha blending
        glEnable(GL_BLEND);

        glBlendFunc(
                GL_SRC_ALPHA,
                GL_ONE_MINUS_SRC_ALPHA
        );
    }

    //start rendering
    protected void beginRender() {
        glUseProgram(shaderProgram);
        glUniform1i(textureUniform, 0);
        glActiveTexture(GL_TEXTURE0);
        glBindVertexArray(vao);
        glBindBuffer(GL_ARRAY_BUFFER, vbo);
    }

    // Draw texture
    protected void drawTexture(
            TextureLoader.Texture texture,
            float[] vertices
    ) {

        if (vertices == null
                || vertices.length != VERTEX_FLOAT_COUNT) {
            throw new IllegalArgumentException(
                    "Invalid 4-point vertex data."
            );
        }

        vertexBuffer.clear();
        vertexBuffer.put(vertices);
        vertexBuffer.flip();

        glBufferSubData(
                GL_ARRAY_BUFFER,
                0L,
                vertexBuffer
        );
        glBindTexture(
                GL_TEXTURE_2D,
                texture.id()
        );
        glDrawArrays(
                GL_TRIANGLE_STRIP,
                0,
                VERTEX_COUNT
        );
    }

    //finish rendering
    protected void endRender() {
        glBindTexture(GL_TEXTURE_2D, 0);
        glBindBuffer(GL_ARRAY_BUFFER, 0);
        glBindVertexArray(0);
        glUseProgram(0);
    }

    @Override
    public void cleanup(){
        if (vertexBuffer != null) {
            vertexBuffer = null;
        }

        if (vbo != 0) {
            glDeleteBuffers(vbo);
            vbo = 0;
        }

        if (vao != 0) {
            glDeleteVertexArrays(vao);
            vao = 0;
        }

        if (shaderProgram != 0) {
            glDeleteProgram(shaderProgram);
            shaderProgram = 0;
        }
    }

    //create shader program
    private int createShaderProgram() {

        int vertexShader = compileShader(
                GL_VERTEX_SHADER,
                VERTEX_SHADER
        );

        int fragmentShader = compileShader(
                GL_FRAGMENT_SHADER,
                FRAGMENT_SHADER
        );

        int program = glCreateProgram();

        glAttachShader(program, vertexShader);
        glAttachShader(program, fragmentShader);

        glLinkProgram(program);

        if (glGetProgrami(program, GL_LINK_STATUS)
                == GL_FALSE) {

            String log = glGetProgramInfoLog(program);

            glDeleteShader(vertexShader);
            glDeleteShader(fragmentShader);
            glDeleteProgram(program);

            throw new IllegalStateException(
                    "Shader linking failed:\n" + log
            );
        }

        glDeleteShader(vertexShader);
        glDeleteShader(fragmentShader);

        return program;
    }

    //compile shader
    private int compileShader(
            int type,
            String source
    ) {

        int shader = glCreateShader(type);

        glShaderSource(shader, source);
        glCompileShader(shader);

        if (glGetShaderi(shader, GL_COMPILE_STATUS)
                == GL_FALSE) {

            String log = glGetShaderInfoLog(shader);

            glDeleteShader(shader);

            throw new IllegalStateException(
                    "Shader compilation failed:\n" + log
            );
        }

        return shader;
    }
}
