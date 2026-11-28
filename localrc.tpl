export JAVA_HOME=/opt/java/amazon-corretto-21
export MVN_HOME=/opt/java/maven

export PATH=$JAVA_HOME/bin:$MVN_HOME/bin:$PATH

which javac
javac --version
sleep 2