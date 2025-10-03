package edu.wisc;

import java.util.HashMap;
import java.util.Map;

class Environment {

  Map<String,Object> values = new HashMap<>(); //current frame
  private final Environment parent;

  //constructor for when there is no parent
  Environment() {
    this(null);
  }


//constructor for when there is a parent
  Environment(Environment parent) {
    this.parent = parent;
  }

  //puts new variable or function in the current
  void define(String name, Object value) {
    values.put(name, value);
  }

  //when passed a name, this will return the Object associated with it
  Object get(String name) { 
  if (values.containsKey(name)) return values.get(name);
  if (parent != null) return parent.get(name);
  throw new RuntimeException("Undefined identifier: '" + name + "'");
}

  void assign(String name, Object value){
    if (values.containsKey(name)) {
      values.put(name, value); 
      return;
    }
    if (parent != null){
      parent.assign(name, value);
      return;
    }
      throw new RuntimeException("Undefined identifier: '" + name + "'");
  }



}
