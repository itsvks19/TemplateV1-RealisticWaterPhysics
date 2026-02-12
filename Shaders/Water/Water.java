package JAVARuntime;

// Useful imports
import java.util.*;

/*
//<JAVA-DOC>
Made By Lucas Leandro (ITsMagic Founder)
This text will appear when user opens the .java file after building the .itjar package for selling the scripts
//>JAVA-DOC<
*/

public class Water extends MaterialShader { 
    private static final boolean DEBUG_MODE = true;

    /// Define shader configs
    @Override
    public String getShaderName() { return "CustomShaders/Water"; }
    @Override
    public float getMinimalSupportedOGL() { return MaterialShader.OGL3; }    
    @Override
    public boolean drawInTransparentRenderer() { return true; }
    
    @Order(idx={0})
    public Color color = new Color(200,200,255);
    @Order(idx={1})
    public Color waterColor = new Color(0, 0.35f, 0.5f);
    @Order(idx={2})
    public Color viewSpecular = new Color();
    @Order(idx={3})
    public Texture texture;
    @Order(idx={4})
    public Texture foam;

    private float waveHeight = 1;
    private float speed = 1f;
    private float scale = 20f;    
    private Shader shader;
    private float time;
    
    /// Run only once
    @Override
    public void start() {
        Shader.Builder builder = new Shader.Builder();
        builder.createProgram();
        
        VertexShader vs = VertexShader.loadFile(this, "WaterVertex");
        builder.setVertexCode(vs);
        
        FragmentShader fs = FragmentShader.loadFile(this, "WaterFragment");
        builder.setFragmentCode(fs);
        
        if(DEBUG_MODE){  
            builder.tryCompileVertex(new CompileErrorListener(){
                 public void onError(String message){
                    Console.log("Vertex shader error: " + message);
                }              
            });                    
            builder.tryCompileFragment(new CompileErrorListener(){
                 public void onError(String message){
                    Console.log("Fragment shader error: " + message);
                 }              
            });
            
            shader = builder.tryCreate(new ShaderErrorListener(){
                 public void onError(String programError, String shaderError){
                     Console.log("Program error " + programError);
                     Console.log("Shader error " + shaderError);
                 }                 
            });
        } else {
            builder.compileVertex();
            builder.compileFragment(); 
            
            shader = builder.create();
        }     
    }

    /// Repeat every frame
    @Override
    public void preRender(OGLES ogles) {
    }

    /// Repeat every camera rendering
    @Override
    public void render(OGLES ogles, Camera camera, MSRenderData renderData) {
         if(shader == null) return;
         OGLES3 ogl = (OGLES3)ogles;
         ogl.setTransparentBlend();
         
         ogl.setIgnoreAttributeException(true);
         ogl.withShader(shader);
         
         float[] viewMatrix = camera.getViewMatrix();
         float[] projectionMatrix = camera.getProjectionMatrix();
         
         ogl.uniformMatrix4("viewMatrix", viewMatrix);
         ogl.uniformMatrix4("projectionMatrix", projectionMatrix);
          
         ogl.uniformColor("diffuse", color);
         ogl.uniformColor("waterColor", waterColor);
         ogl.uniformColor("ambientColor", WorldController.getLightSettings().getAmbientColor());
         ogl.uniformColor("viewSpecular", viewSpecular);
         if(texture != null){
              ogl.uniformTexture("albedo", texture);
         } else {
             ogl.uniformTexture("albedo", Texture.white());
         }
         if(foam != null){
              ogl.uniformTexture("foam", foam);
         } else {
             ogl.uniformTexture("foam", Texture.black());
         }
         
         ogl.uniformFloat("time", time);
         ogl.uniformFloat("waveHeight", waveHeight);
         ogl.uniformFloat("scale", scale);
         ogl.uniformVector3("cameraPosition", camera.getRenderCameraPosition());
         
         ogl.uniformColor("fogColor", WorldController.getLightSettings().getFogColor());
         ogl.uniformVector4("fogOptions", 
            WorldController.getLightSettings().isEnableFog()?1:0,
            WorldController.getLightSettings().getFogStart(),            
            WorldController.getLightSettings().getFogEnd(), 
            WorldController.getLightSettings().getFogType()
         );
         
         for(int rv = 0; rv < renderData.vertexCount(); rv++){
             RenderableVertex rVertex = renderData.renderableVertexAt(rv);
             Vertex vertex = rVertex.vertex;
             
             if(rVertex.objectCount() > 0){
             
               applyVertexAttributes(vertex, ogl);
              
               for(int ro = 0; ro < rVertex.objectCount();ro ++){
                   RenderableObject rObject = rVertex.objectAt(ro);
                   if(rObject.isVisibleByCamera()){
                    
                       float[] modelMatrix = rObject.getRenderMatrix();
                       ogl.uniformMatrix4("modelMatrix", modelMatrix);
                    
                       NativeIntBuffer triangles = vertex.getTrianglesBuffer();
                       ogl.drawTriangles(triangles);
                   } 
                }
             }
         }
         
         ogl.releaseAttributes();
         ogl.releaseShader();
    }
    
    private void applyVertexAttributes(Vertex vertex, OGLES ogl){
         NativeFloatBuffer vertices = vertex.getVerticesBuffer();
         if (vertices != null) {
              ogl.attributeVector3("position", vertices);
         }

    }

    /// Repeat every frame
    @Override
    public void posRender(OGLES ogles) {
        
    }

    public void setWaveHeight(float v){
        this.waveHeight = v;
    }
    public void setScale(float v){
        this.scale = v;
    }
    public void setSpeed(float v){
        this.speed = v;
    }
    public void setTime(float v){
        this.time = v;
    }
}
