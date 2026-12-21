#include<iostream>
#include<vector>
#include<limits>
#include<sstream>
using namespace std;

int n,m;
vector<vector<bool>> explored;
const int dx[4]={-1,1,0,0};
const int dy[4]={0,0,-1,1};

bool dfs(const vector<vector<char>>& maze,int x,int y)
{
    if(maze[x][y]=='G')
        return true;

    explored[x][y]=false;
    bool flag=false;
    for(int d=0;d<4 and !flag;d++)
    {
        int nx=x+dx[d];
        int ny=y+dy[d];
        if(nx<0 or nx>=n or ny<0 or ny>=m)
            continue;
        if(maze[nx][ny]=='#' or !explored[nx][ny])
            continue;
        flag=dfs(maze,nx,ny);
    }
    return flag;
} 

int main()
{
    int T;cin>>T;
    for(int i=0;i<T;i++)
    {
        cin>>n>>m;
        explored.assign(n,vector<bool>(m,true));
        cin.ignore(numeric_limits<streamsize>::max(), '\n');
        vector<vector<char>> maze(n,vector<char>(m));
        int x,y;
        for(int i=0;i<n;i++)
        {
            string str;cin>>str;
            istringstream istr(str);
            for(int j=0;j<m;j++)
            {
                char temp;istr>>temp;
                maze[i][j]=temp;
                if(temp=='S')
                {
                    x=i;
                    y=j;
                }
            }
        }
        bool flag=dfs(maze,x,y);
        if(flag)
            cout<<"exist!"<<'\n';
        else
            cout<<"not exist!"<<'\n';
    }
    return 0;
}