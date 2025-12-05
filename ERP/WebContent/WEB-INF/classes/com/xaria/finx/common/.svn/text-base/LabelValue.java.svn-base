package com.xaria.finx.common;

import java.io.Serializable;
import java.sql.Date;
import java.util.Comparator;

import com.xaria.finx.util.Helper;

/**
 * A simple JavaBean to represent label-value pairs. This is most commonly used
 * when constructing user interface elements which have a label to be displayed
 * to the user, and a corresponding value to be returned to the server. One
 * example is the <code>&lt;html:options&gt;</code> tag.
 * <p/>
 * <p/>
 * Note: this class has a natural ordering that is inconsistent with equals.
 * </p>
 *
 * @see org.apache.struts.util.LabelValueBean
 */
public class LabelValue implements Comparable, Serializable {
    private static final long serialVersionUID = 3689355407466181430L;

    /**
     * Comparator that can be used for a case insensitive sort of
     * <code>LabelValue</code> objects.
     */
    public static final Comparator CASE_INSENSITIVE_ORDER = new Comparator() {
        public int compare(Object o1, Object o2) {
            String label1 = ((LabelValue) o1).getLabel();
            String label2 = ((LabelValue) o2).getLabel();
            return label1.compareToIgnoreCase(label2);
        }
    };


    // ----------------------------------------------------------- Constructors


    /**
     * Default constructor.
     */
    public LabelValue() {
        super();
    }

    /**
     * Construct an instance with the supplied property values.
     *
     * @param label The label to be displayed to the user.
     * @param value The value to be returned to the server.
     */
    public LabelValue(String label, String value) {
        this.label = label;
        this.value = value;
    }
    public LabelValue(String lable,Long value ) {
    	this.label = lable;
        this.lableValue = value;
    }
    
    public LabelValue(String lable,String lable2,Long value ) {
    	this.label = lable +" - "+lable2;
        this.lableValue = value;
    }
    
    public LabelValue(Long value,String lable,String lable2 ) {
    	this.label = lable +"/"+lable2;  
        this.lableValue = value;
    }
    
    public LabelValue(Object lable,Object value,Object nullValue) throws Exception{
    	this.label = Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT, (Date)lable);
        this.value = Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT, (Date)value);
    }

    // ------------------------------------------------------------- Properties


    /**
     * The property which supplies the option label visible to the end user.
     */
    private String label = null;

    public String getLabel() {
        return this.label;
    }

    public void setLabel(String label) {
        this.label = label;
    }


    /**
     * The property which supplies the value returned to the server.
     */
    private String value = null;

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    private Long lableValue =null;
    // --------------------------------------------------------- Public Methods



	/**
     * Compare LabelValueBeans based on the label, because that's the human
     * viewable part of the object.
     *
     * @see Comparable
     */
    public int compareTo(Object o) {
        // Implicitly tests for the correct type, throwing
        // ClassCastException as required by interface
        String otherLabel = ((LabelValue) o).getLabel();

        return this.getLabel().compareTo(otherLabel);
    }

    /**
     * Return a string representation of this object.
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("LabelValue[");
        if(this.lableValue !=null){
        	sb.append(this.lableValue);
        }else{
        	sb.append(this.label);
        }
        sb.append(", ");
        sb.append(this.value);
       // sb.append(this.id);
        sb.append("]");
        return (sb.toString());
    }

    /**
     * LabelValueBeans are equal if their values are both null or equal.
     *
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof LabelValue)) {
            return false;
        }

        LabelValue bean = (LabelValue) obj;
        int nil = (this.getValue() == null) ? 1 : 0;
        nil += (bean.getValue() == null) ? 1 : 0;

        if (nil == 2) {
            return true;
        } else if (nil == 1) {
            return false;
        } else {
            return this.getValue().equals(bean.getValue());
        }

    }

    /**
     * The hash code is based on the object's value.
     *
     * @see java.lang.Object#hashCode()
     */
    public int hashCode() {
        return (this.getValue() == null) ? 17 : this.getValue().hashCode();
    }

	/**
	 * @return the lableValue
	 */
	public Long getLableValue() {
		return lableValue;
	}

	/**
	 * @param lableValue the lableValue to set
	 */
	public void setLableValue(Long lableValue) {
		this.lableValue = lableValue;
	}
}