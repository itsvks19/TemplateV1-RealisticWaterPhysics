/** @Author ITsMagic */
@Order(idx = {1})
public float waveHeight = 2;

@Order(idx = {2})
public float waveScale = 20f;

@Order(idx = {3})
public float speed = 1f;

@Order(idx = {4})
public float width = 20;

@Order(idx = {5})
public float resolution = 1f;

@AutoWired private ModelRenderer mr;

private float time;
private int latestEffectiveResolution = 0;

/// Run only once
@Override
public void start() {}

/// Repeat every frame
@Override
public void repeat() {
  update();
}

@Override
public void stoppedRepeat() {
  update();
}

void update() {
  if (myObject == null) return;

  int effectiveResolution = (int) (resolution * width);
  if(effectiveResolution % 2 != 0) effectiveResolution++;
  if (effectiveResolution != latestEffectiveResolution) {
    latestEffectiveResolution = effectiveResolution;
    Vertex vertex = SubdividedPlane.build(effectiveResolution);
    setVertex(vertex);
  }
  
  myObject.setScale(width/2f, 1, width/2f);

  Material mat = getMat();
  Water shader = mat.customShader;
  if (shader == null) return;

  myObject.rotation.setIdentity();
  time += Math.bySecond(speed * 0.2f);

  shader.setWaveHeight(waveHeight);
  shader.setScale(waveScale);
  shader.setSpeed(speed);
  shader.setTime(time);
}

private Material getMat() {
  if (mr != null) {
    return mr.material;
  }
  ModelRenderer mrr = myObject.findComponent(ModelRenderer.class);
  return mrr.material;
}

private void setVertex(Vertex v) {
  if (mr != null) {
    mr.setVertex(v);
  } else {
    ModelRenderer mrr = myObject.findComponent(ModelRenderer.class);
    mrr.setVertex(v);
  } 
}

public float getWaveHeight() {
  return waveHeight;
}

public float getTime() {
  return time;
}

public float getWaveScale() {
  return waveScale;
}
