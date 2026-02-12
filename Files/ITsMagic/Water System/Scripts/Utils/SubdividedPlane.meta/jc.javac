/** @Author ITsMagic */
public class SubdividedPlane {

  public static Vertex build(int r) {
    SubdividedPlane p = new SubdividedPlane(r);
    Vertex v = new Vertex();
    v.setVertices(p.getVertices());
    v.setTriangles(p.getTriangles());
    return v;
  }

  private int resolution;
  private NativeFloatBuffer vertices;
  private NativeIntBuffer triangles;

  public SubdividedPlane(int resolution) {
    this.resolution = resolution;

    int verticesCount = resolution * resolution;
    int faces = (resolution - 1) * (resolution - 1);
    int trianglesCount = faces * 2;
    float percentageResolution = resolution - 1f;

    Vector3Buffer vertices = new Vector3Buffer(new NativeFloatBuffer(verticesCount * 3));
    NativeIntBuffer triangles = new NativeIntBuffer(trianglesCount * 3);

    int i = 0;
    for (int x = 0; x < resolution; x++) {
      float xp = (float) (x) / percentageResolution;
      for (int y = 0; y < resolution; y++) {
        float yp = (float) (y) / percentageResolution;

        vertices.set(i, (xp - 0.5f) * 2f, 0, (yp - 0.5f) * 2f);
        i++;
      }
    }

    int trianglesStride = 0;
    for (int x = 0; x < resolution; x++) {
      for (int y = 0; y < resolution; y++) {
        if (y < resolution - 1 && x < resolution - 1) {
          triangles.set(trianglesStride, y + (x * resolution));
          trianglesStride++;

          triangles.set(trianglesStride, y + 1 + (x * resolution));
          trianglesStride++;

          triangles.set(trianglesStride, y + ((x + 1) * resolution));
          trianglesStride++;
        }
      }
    }
    for (int x = 0; x < resolution - 1; x++) {
      for (int y = 0; y < resolution - 1; y++) {
        triangles.set(trianglesStride, y + 1 + ((x + 1) * resolution));
        trianglesStride++;

        triangles.set(trianglesStride, y + ((x + 1) * resolution));
        trianglesStride++;

        triangles.set(trianglesStride, y + 1 + (x * resolution));
        trianglesStride++;
      }
    }

    this.triangles = triangles;
    this.vertices = vertices.getFloatBuffer();
  } 

  public NativeFloatBuffer getVertices() {
    return vertices;
  }

  public NativeIntBuffer getTriangles() {
    return triangles;
  }
}