package com.cache.model;

public class Movies   
{  

int Movid;
String Movname;
String Actname;
public Movies(int movid, String movname, String actname) {
	super();
	Movid = movid;
	Movname = movname;
	Actname = actname;
}
public int getMovid() {
	return Movid;
}
public void setMovid(int movid) {
	Movid = movid;
}
public String getMovname() {
	return Movname;
}
public void setMovname(String movname) {
	Movname = movname;
}
public String getActname() {
	return Actname;
}
public void setActname(String actname) {
	Actname = actname;
}



}  