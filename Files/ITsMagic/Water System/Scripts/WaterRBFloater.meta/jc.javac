/** @Author ITsMagic */
public class WaterRBFloater extends Component implements IWaterRBFloater {
  @Order(idx = {1})
  public float forceMultiplier = 1f;

  @Order(idx = {2})
  public float unbounce = 1f;

  @Order(idx = {3})
  public float rotationDamping = 10f;

  @Order(idx = {4})
  public float volume = 0.5f;

  @Order(idx = {5})
  public float sideForce = 1f;

  @Singleton 
  private WaterController con;

  private WaterRigidbody rb;
  private GizmoObject go;

  /// Run only once
  @Override
  public void start() {

  }

  /// Repeat every frame
  @Override
  public void repeat() {
    drawGizmo();
    findRB();
    if (rb == null) return;
    if (rb.getForceMultiplier() <= 0) return;
    rb.addFloater(this);
    
    determineUpForce();    
    determineSideForce();
  }

  public void determineUpForce() {
    if(con == null) return;
    Vector3 pos = myObject.globalPosition;
    Vector3 down = new Vector3(0, -volume / 2f, 0);
    Vector3 point = pos + down;

    IWaterPhysics water = con.findInside(point);
    if (water != null) {
      float f = water.getForce(point);
      if (f > 0) {
        f *= forceMultiplier * rb.getMass() * rb.getForceMultiplier();

        float downForce = rb.getVelocity().y;

        if (downForce < 0) {
          downForce *= -1f;
        } else {
          downForce = 0;
        }

        f += downForce * unbounce * rb.getBounce();

        f *= 0.18f;

        Vector3 forceLocation = myObject.up();
        forceLocation.y = 0;
        if (forceLocation.length() > 0) {
          forceLocation.normalizeLocal();
        } else {
          forceLocation.y = 1;
        }

        Vector3 relativePos = pos - myObject.getMainParent().globalPosition;

        forceLocation += relativePos;
        forceLocation.divLocal(rotationDamping);

        rb.addForce(new Vector3(0, f, 0), forceLocation);
      }
    }
  }

  public void determineSideForce() {
    if(con == null) return;
    Vector3 pos = myObject.globalPosition;
    Vector3 down = new Vector3(0, -volume / 2f, 0);

    Vector3 point = pos + down;

    IWaterPhysics water = con.findInside(point);
    if (water != null) {
      Vector3 normal = water.getNormal(point);

      float f = water.getForce(point);
      // f = 1f - f;
      f = Math.clamp(0f, f, 1f);
      if (f > 0) {
        normal.y = 0;
        if (normal.length() <= 0f) {
          return;
        }
        normal.normalizeLocal();
        normal.mulLocal(f * 0.01f * sideForce);

        Vector3 relativePos = pos - myObject.getMainParent().globalPosition;
        rb.addForce(normal, relativePos);
      }
    }
  }

  @Override
  public void stoppedRepeat() {
    drawGizmo();
  }

  public WaterRigidbody findRB() {
    if (rb == null) {
      rb = myObject.getMainParent().findComponent(WaterRigidbody.class);
    }
    return rb;
  }

  private void drawGizmo() {
    if (go == null) {
      go = new GizmoObject(Vertex.loadPrimitive(Vertex.SPHERE));
      go.setRenderMode(GizmoElement.RenderMode.WireFrame);
      go.setColor(new Color(255, 255, 0));
    }
    go.setPosition(myObject.globalPosition);
    go.setScale(volume);
    Gizmo.draw(go);
  }
  
  /* override */
  /*public SpatialObject getObject() {
    return myObject;
  }*/

} 
