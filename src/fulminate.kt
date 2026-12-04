import java.awt.GridLayout
import java.io.File

fun main(){
    val rows = File("src/rectangle.txt").readLines()

    var squares = 0


    for (index in rows.indices){
       var curRow = rows[index]
       var tagIndex = curRow.indexOf('#')

        while(tagIndex > 0){

           if (checkTag(rows,tagIndex,index)){
               squares++
            }

            println(curRow)

            curRow = curRow.replaceRange(tagIndex,tagIndex+1,".")
            tagIndex = curRow.indexOf('#')

        }


    }
    print(squares)


}


fun checkTag(rows : List<String>,tagIndex: Int,rowIndex:Int) : Boolean{

    val curRow = rows[rowIndex]



    var nextTagIndex = curRow.substring(tagIndex+1).indexOf("#")

    if (nextTagIndex == -1){
        return false
    }

    nextTagIndex+=tagIndex+1

    if (nextTagIndex >= curRow.length-1){
        return false
    }


    var nextTag = false

    for (index in rowIndex+1..rows.size-1){

        if (rows[index][nextTagIndex] == '#'){
            nextTag = true
            break
        }

    }
    if (!nextTag){
        return false
    }

    nextTag = false

    for (index in rowIndex+1..rows.size-1){

        if (rows[index][tagIndex] == '#'){
            nextTag = true
            break
        }

    }

    if (!nextTag){
        return false
    }

    return true


}