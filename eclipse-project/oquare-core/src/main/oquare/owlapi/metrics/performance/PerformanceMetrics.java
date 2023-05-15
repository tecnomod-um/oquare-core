package oquare.owlapi.metrics.performance;

public class PerformanceMetrics {

	private Long 	jvmMaxMem = null;
	private Long oquareExecutionTime = null;
	private Integer classesInSignature = null;
	private Integer leafClassesInSignature = null;
	private Long	classificationTime = null;
	private Long	neo4GraphBuiltTime = null;
	private Long	pathSearchTime = null;
	private Double	perctOfFreeMemAtTheEnd = null;
	
	public PerformanceMetrics () {
		this.jvmMaxMem = Runtime.getRuntime().maxMemory();
	}
	
	// GETTERS AND SETTERS
	
	public Long getJvmMaxMem() {
		return jvmMaxMem;
	}
	
	public Long getOquareExecutionTime() {
		return oquareExecutionTime;
	}
	
	public void setOquareExecutionTime(Long oquareExecutionTime) {
		this.oquareExecutionTime = oquareExecutionTime;
	}
	
	public Integer getClassesInSignature() {
		return classesInSignature;
	}
	
	public void setClassesInSignature(Integer classesInSignature) {
		this.classesInSignature = classesInSignature;
	}
	
	public Integer getLeafClassesInSignature() {
		return leafClassesInSignature;
	}
	
	public void setLeafClassesInSignature(Integer leafClassesInSignature) {
		this.leafClassesInSignature = leafClassesInSignature;
	}
	
	public Long getClassificationTime() {
		return classificationTime;
	}
	
	public void setClassificationTime(Long classificationTime) {
		this.classificationTime = classificationTime;
	}
	
	public Long getNeo4GraphBuiltTime() {
		return neo4GraphBuiltTime;
	}
	
	public void setNeo4GraphBuiltTime(Long neo4GraphBuiltTime) {
		this.neo4GraphBuiltTime = neo4GraphBuiltTime;
	}
	
	public Long getPathSearchTime() {
		return pathSearchTime;
	}
	
	public void setPathSearchTime(Long pathSearchTime) {
		this.pathSearchTime = pathSearchTime;
	}
	
	public Double getPerctOfFreeMemAtTheEnd() {
		return perctOfFreeMemAtTheEnd;
	}
	
	public void setPerctOfFreeMemAtTheEnd(Double perctOfFreeMemAtTheEnd) {
		this.perctOfFreeMemAtTheEnd = perctOfFreeMemAtTheEnd;
	}
	
	// TO STRING
	
	public String toString(String tabulation) {
		String result = "";
		result += tabulation+"-jvmMaxMem: "+getJvmMaxMem();
		result += "\n";
		result += tabulation+"-classesInSignature: "+getClassesInSignature();
		result += "\n";
		result += tabulation+"-leafClassesInSignature: "+getLeafClassesInSignature();
		result += "\n";
		result += tabulation+"-classificationTime: "+getClassificationTime();
		result += "\n";
		result += tabulation+"-neo4GraphBuiltTime: "+getNeo4GraphBuiltTime();
		result += "\n";
		result += tabulation+"-pathSearchTime: "+getPathSearchTime();
		result += "\n";
		result += tabulation+"-perctOfFreeMemAtTheEnd: "+getPerctOfFreeMemAtTheEnd();
		result += "\n";
		return result;
	}
	
}
