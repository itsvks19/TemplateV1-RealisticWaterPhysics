/** @Author ITsMagic */
public class WaterPhysics extends Component implements IWaterPhysics {

  @Order(idx = {0})
  public float depth = 3f;

  @AutoWired 
  private WaterSystem ws;
  @Singleton 
  private WaterController con;
  private Vector3 globalPos;
  private Vector3 globalSca;
  private GizmoObject go;

  /// Run only once
  @Override
  public void start() {
    con.add(this);
  }

  /// Repeat every frame
  @Override
  public void repeat() {
    update();
  }

  @Override
  public void stoppedRepeat() {
    update();
    drawGizmo();
  }

  void update() {
    if (depth < 0) {
      depth = 0;
    }
    globalPos = myObject.globalPosition;
    globalSca = myObject.globalScale;
  }

  private void drawGizmo() {
    if (go == null) {
      go = new GizmoObject(Vertex.loadPrimitive(Vertex.CUBE));
      go.setRenderMode(GizmoElement.RenderMode.WireFrame);
      go.setColor(new Color(0, 255, 0));
    }
    WaterSystem ws = getWS();
    if (ws == null) return;

    float h = ws.getWaveHeight();
    Vector3 scale = globalSca;
    Vector3 pos = globalPos;
    go.setPosition(pos.x, pos.y - (depth / 2), pos.z);
    go.setScale(scale.x * 2f, (h / 2f) + depth, scale.z * 2f);
    Gizmo.draw(go);
  }

  private WaterSystem getWS() {
    if (ws == null) {
      ws = myObject.findComponent(WaterSystem.class);
    }
    return ws;
  }

  /* override */
  /*public SpatialObject getObject() {
    return myObject;
  }*/

  /* override */
  public boolean isInside(Vector3 pos) {
    WaterSystem ws = getWS();
    float h = ws.getWaveHeight();

    float xmi = globalPos.x - globalSca.x;
    float xma = globalPos.x + globalSca.x;

    float zmi = globalPos.z - globalSca.z;
    float zma = globalPos.z + globalSca.z;

    float ymi = globalPos.y - depth;
    float yma = globalPos.y + (h);

    if (xmi > pos.x) return false;
    if (xma < pos.x) return false;

    if (zmi > pos.z) return false;
    if (zma < pos.z) return false;

    if (ymi > pos.y) return false;
    if (yma < pos.y) return false;

    return true;
  }

  /* override */
  public float getForce(Vector3 pos) {
    if (!isInside(pos)) return 0;
    WaterSystem ws = getWS();

    float height = getHeight(pos);

    if (pos.y > height) {
      return 0;
    }
    float diff = height - pos.y;
    return diff;
  }

  /* override */
  public float getHeight(Vector3 pos) {
    if (!isInside(pos)) return 0;
    WaterSystem ws = getWS();
    float wh = ws.getWaveHeight();
    float t = ws.getTime();
    float px = pos.x / ws.getWaveScale();
    float pz = pos.z / ws.getWaveScale();
    float height = WaterAlgorithm.height(px, pz, t);
    height *= wh;
    height += globalPos.getY() - (wh / 2f);
    return height;
  }

  /* override */
  public Vector3 getNormal(Vector3 pos) {
    if (!isInside(pos)) return null;
    Vector3 h0 = pos.copy();
    h0.y = getHeight(pos);   

    Vector3 h1 = null;
    {
      Vector3 pp = pos + new Vector3(0.1f, 0, 0);
      if (!isInside(pp)) {
        pp = pos + new Vector3(-0.1f, 0, 0);
      }
      h1 = pp;
      h1.y = getHeight(pp);
    }
    Vector3 h2 = null;
    {
      Vector3 pp = pos + new Vector3(0, 0, 0.1f);
      if (!isInside(pp)) {
        pp = pos + new Vector3(0, 0, 0.1f);
      }
      h2 = pp;
      h2.y = getHeight(pp);
    }

    Vector3 v0 = h0;
    Vector3 v1 = h1;
    Vector3 v2 = h2;
    Vector3 n = Vector3.triangleNormal(v0, v1, v2);    
    if(n.dot(Vector3.up()) < 0){
        n = n * -1f;
    }
    return n;
  } 
}
