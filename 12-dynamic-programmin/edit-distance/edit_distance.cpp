// #include <bits/stdc++.h>
// using namespace std;

// class Solution {
// public:
//     int minDistance(string word1, string word2) {
//         // keep word2 shorter to reduce usage
//         if(word2.size() > word1.size()){
//             swap(word1, word2);
//         }

//         int m = word1.size();
//         int n = word2.size();

//         vector<int> prev(n + 1, 0);

//         // base case
//         // insert all target characters
//         for(int j = 0; j <= n; j++){
//             prev[j] = j;
//         }

//         for(int i = 1; i <= m; i++){
//             vector<int> curr(n + 1, 0);

//             // base case
//             // for current row
//             curr[0] =i;

//             for(int j = 1; j <= n; j++){
//                 if(word[i - 1] == word[j - 1]){
//                     curr[j] = prev[j - 1];
//                 } else{
//                     int insert = curr[j - 1];
//                     int del = prev[j];
//                     int repalce = prev[j - 1];

//                     curr[j] = 1 + min({insert, del, replace});
//                 }
//             }
//             prev = curr;
//         }

//         return prev[n];
//     }
// };

// int main(){
//     string s1 = "kitten";
//     string s2 = "sitting";
//     Solution s = new Solution();
//     int minDistanceCal = s.minDistance(s1, s2);
//     cout << "Min distance: " << minDistanceCal << endl;
// }