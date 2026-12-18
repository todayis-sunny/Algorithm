// [G5] 01374-강의실
import java.util.PriorityQueue
import java.util.StringTokenizer

fun main() {
    class Solution {
        lateinit var st: StringTokenizer
        val sb = StringBuilder()
        var N = 0
        lateinit var lectures : MutableList<Lecture>
        val pq = PriorityQueue<Int>()
        var ans = 0
        fun execute() {
            input()
            solve()
            output()
        }

        fun input() {
            // 입력
            N = readln().toInt()
            lectures = MutableList(N) {
                st = StringTokenizer(readln())
                st.nextToken().toInt()
                val start = st.nextToken().toInt()
                val end = st.nextToken().toInt()
                Lecture(start, end)
            }
        }

        fun solve() {
            // 1. 시작시각 정렬후 종료시각 정렬
            lectures.sortWith(compareBy({ it.start }, { it.end }))
            // 2. 우선순위 큐에 넣기
            for (lecture in lectures) {
                while (pq.isNotEmpty() && pq.peek() <= lecture.start) {
                    pq.poll()
                }
                pq.offer(lecture.end)
                ans = maxOf(ans, pq.size)
            }
            // 3. 정답처리
            sb.append(ans)
        }

        fun output() {
            println(sb.toString())
        }
    }
    Solution().execute()
}

data class Lecture(val start: Int, val end: Int)
