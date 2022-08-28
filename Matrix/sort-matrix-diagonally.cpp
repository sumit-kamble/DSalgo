// function to sort the matrix diagonally
vector<vector<int>> diagonalSort(vector<vector<int>> &mat)
{
	int n = mat.size();
  int m = mat[0].size(); 

	// all elements on same diagonal have same i-j result.
	// use a hash table to map the daigonal id to a min heap
	unordered_map<int, priority_queue<int, vector<int>, greater<int>>> map;

	// traverse the matrix row by row
	for (int i = 0; i < n; i++){
     for (int j = 0; j < m; j++){
     
			// add the [i,j]th element to the min heap mapped
			// to the key i-j in the hash table
			map[i - j].push(mat[i][j]);
		}
	}

	// finally to put the elements back into the matrix
	for (int i = 0; i < n; i++){
		for (int j = 0; j < m; j++){
			// put the minimum of the heap at location i,j
			mat[i][j] = map[i - j].top();
			// pop the minimum from the heap
			map[i - j].pop();
		}
	}

	return mat;
}
