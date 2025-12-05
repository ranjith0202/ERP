package com.xaria.lionerp.lookup.bean;
/**
 * Class GridEvent
 * @author Babu.G
 * This class will hold the information about event action that needs to perform
 * i.e onclick,onpress,hover etc
 */
public class GridEvent {

	/**Event Type */
	public String eventType;
	/**Event Name*/
	public String eventName;
	
	public GridEvent (){}
	
	public GridEvent(String eventType,String eventName){
		this.eventType = eventType;
		this.eventName = eventName;
	}
	
	public String getEventType() {
		return eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}
	public String getEventName() {
		return eventName;
	}
	public void setEventName(String eventName) {
		this.eventName = eventName;
	}
}
