/** @Author ITsMagic */
private List<IWaterPhysics> waters = new ArrayList();

private List<IWaterPhysics> removeWaters = new ArrayList();

/// Run only once
@Override
public void start() {}

/// Repeat every frame
@Override
public void repeat() {
  for (int x = 0; x < waters.size(); x++) {
    IWaterPhysics p = waters.get(x);
    if (p.getObject() == null) {
      removeWaters.add(p);
    }
  }
  waters.removeAll(removeWaters);
  removeWaters.clear();
}

public void add(IWaterPhysics p) {
  waters.add(p);
}

public IWaterPhysics findInside(Vector3 pos) {
  for (int x = 0; x < waters.size(); x++) {
    IWaterPhysics p = waters.get(x);
    if (p.isInside(pos)) {
      return p;
    } 
  }
  return null;
}

public int count() {
  return waters.size();
}

public IWaterPhysics get(int x) {
  return waters.get(x);
}