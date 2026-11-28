#! /bin/bash 
###########################################
#
###########################################

# constants
baseDir=$(cd `dirname "$0"`;pwd)
PKG_NAME=tutorials.aop
# functions

# main 
[ -z "${BASH_SOURCE[0]}" -o "${BASH_SOURCE[0]}" = "$0" ] || return
cd $baseDir/../../../../../..
rootDir=`pwd`

./scripts/run.sh $PKG_NAME.Sample
