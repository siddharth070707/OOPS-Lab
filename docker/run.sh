#!/bin/bash
set -e

LAB=${LAB:-/lab}
C=${OUT_BASE:-$LAB/classes}
LIB_DIR=${LIB_DIR:-$LAB/lib}
FX_MODS="--module-path ${FX_PATH:-/usr/share/openjfx/lib} --add-modules javafx.controls,javafx.media"

menu() {
    echo "=============================================="
    echo "  OOP Lab (CS23322) - Veerla Nikhil Siddharth"
    echo "  Register Number: 2117250020503"
    echo "=============================================="
    echo "  01  Sum of numbers from 1 to N"
    echo "  02  Prime number check and range"
    echo "  03  Fibonacci sequence using recursion"
    echo "  04  Classes and objects (Car)"
    echo "  05  Inheritance (Shape, Circle, Rectangle)"
    echo "  06  Banking system using interfaces"
    echo "  07  Exception handling (divide by zero)"
    echo "  08  Multithreaded race"
    echo "  09  Generic binary tree (DFS and BFS)"
    echo "  10  Client-server connection using sockets"
    echo "  11  MySQL database connectivity using JDBC"
    echo "  12  Multithreaded server using Java RMI"
    echo "  13  Temperature converter GUI (Swing)"
    echo "  14  Media player (JavaFX)"
    echo "  15  Real-time data visualization (JavaFX)"
    echo "=============================================="
}

n="$1"
if [ -z "$n" ]; then
    menu
    read -r -p "Enter experiment number (1-15): " n
fi

# Strip leading zero for uniform matching
n=$((10#$n)) 2>/dev/null || { echo "Please enter a number from 1 to 15."; exit 1; }

case "$n" in
    1)  java -cp "$C/Exp01_SumOfNumbers" heyjava.expone ;;
    2)  java -cp "$C/Exp02_PrimeCheck" heyjava.exp_two ;;
    3)  java -cp "$C/Exp03_FibonacciRecursion" three.fibo ;;
    4)  java -cp "$C/Exp04_ClassesAndObjects" clg.Car1 ;;
    5)  java -cp "$C/Exp05_Inheritance" clg.main1 ;;
    6)  java -cp "$C/Exp06_InterfaceBanking" main_progs.main_6 ;;
    7)  java -cp "$C/Exp07_ExceptionHandling" record.exp7 ;;
    8)  java -cp "$C/Exp08_MultithreadedRace" record.VeerlaNikhilSiddharth ;;
    9)  java -cp "$C/Exp09_GenericBinaryTree" record.VeerlaNikhilSiddharth ;;
    10)
        CP="$C/Exp10_SocketProgramming"
        echo "----- Starting Socket Server -----"
        java -cp "$CP" task.Server &
        SERVER_PID=$!
        trap 'kill "$SERVER_PID" 2>/dev/null || true' EXIT
        sleep 1
        echo "----- Running Socket Client -----"
        java -cp "$CP" task.Client
        ;;
    11)
        java -cp "$C/Exp11_JDBC:$LIB_DIR/*" databaseconnection.mainprg11 ;;
    12)
        CP="$C/Exp12_RMI"
        echo "----- Starting RMI Server -----"
        java -cp "$CP" Server &
        SERVER_PID=$!
        trap 'kill "$SERVER_PID" 2>/dev/null || true' EXIT
        sleep 2
        echo "----- Running RMI Client -----"
        java -cp "$CP" Client
        ;;
    13)
        java -cp "$C/Exp13_TemperatureConverter" Task1 ;;
    14)
        cd "$LAB/Exp14_MediaPlayer" && java $FX_MODS -cp "$C/Exp14_MediaPlayer" programs.Task10 ;;
    15)
        java $FX_MODS -cp "$C/Exp15_RealTimeDataVisualization" Task1 ;;
    *)
        echo "Please enter a number from 1 to 15."
        exit 1
        ;;
esac
