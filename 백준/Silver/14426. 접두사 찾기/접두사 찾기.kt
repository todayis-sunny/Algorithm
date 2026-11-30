// [S1] 14426 - 접두사 찾기
import java.util.StringTokenizer

fun main() {
    class Solution {
        lateinit var st: StringTokenizer
        val sb = StringBuilder()
        var N = 0
        var M = 0
        val trie = Trie()
        var ans = 0
        fun execute() {
            input()
            solve()
            output()
        }

        fun input() {
            // 1. N, M 입력
            st = StringTokenizer(readln())
            N = st.nextToken().toInt()
            M = st.nextToken().toInt()
            // 2. 집합 S포함 문자열 입력
            repeat(N) {
                trie.insert(readln())
            }
            // 3. 검사해야 하는 문자열 입력
            repeat(M) {
                ans += trie.isStartWith(readln())
            }
        }

        fun solve() {
            sb.append(ans)
        }

        fun output() {
            println(sb.toString())
        }
    }
    Solution().execute()
}

class Trie {
    val root = TrieNode()

    fun insert(s: String) {
        var cur = root
        for (ch in s) {
            val i = ch - 'a'
            if (cur.children[i] == null) {
                cur.children[i] = TrieNode()
            }
            cur = cur.children[i]!!
        }
        cur.isEnd = true
    }

    fun isStartWith(s: String): Int {
        var cur = root
        for (ch in s) {
            val i = ch - 'a'
            if (cur.children[i] == null) {
                return 0
            }
            cur = cur.children[i]!!
        }
        return 1
    }
}

class TrieNode {
    val children = Array<TrieNode?>(26) { null }
    var isEnd = false
}
