/** @Author ITsMagic */
@Order(idx = {1})
public float forceMultiplier = 1f;

@Order(idx = {2})
public float unbounce = 0.2f;

@Order(idx = {3})
public float rotationDamping = 2f;

@Singleton private WaterController con;
@AutoWired private Rigidbody rb;

private Set<IWaterRBFloater> floaters = new HashSet();
private List<IWaterRBFloater> removeFloaters = new ArrayList();

/// Run only once
@Override
public void start() {}

/// Repeat every frame
@Override
public void repeat() {
  for (IWaterRBFloater p : floaters) {
    if (p.getObject() == null) {
      removeFloaters.add(p);
    }
  }
  floaters.removeAll(removeFloaters);
  removeFloaters.clear();
}

public void addFloater(IWaterRBFloater f) {
  floaters.add(f);
}

public void addForce(Vector3 force, Vector3 pos) {
  force.divLocal(floaters.size());
  pos.divLocal(rotationDamping);
  rb.addForce(force, pos);
} 

public float getMass() {
  return rb.mass;
}

public Vector3 getVelocity() {
  return rb.velocity;
}

public float getForceMultiplier() {
  return forceMultiplier;
}

public float getBounce() {
  return unbounce;
}

private static class Force {
  Vector3 force = null;
  Vector3 pos = null;
  Vector3 normal = null;

  public Force(Vector3 f, Vector3 p, Vector3 n) {
    if (f != null) {
      this.force = f.copy();
    }
    if (p != null) {
      this.pos = p.copy();
    }
    if (n != null) {
      this.normal = n.copy();
    }
  }
}